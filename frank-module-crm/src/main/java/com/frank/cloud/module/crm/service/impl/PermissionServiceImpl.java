package com.frank.cloud.module.crm.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjUtil;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.crm.entity.PermissionDO;
import com.frank.cloud.module.crm.entity.bo.PermissionCreateReqBO;
import com.frank.cloud.module.crm.entity.bo.PermissionTransferReqBO;
import com.frank.cloud.module.crm.mapper.PermissionMapper;
import com.frank.cloud.module.crm.service.BusinessService;
import com.frank.cloud.module.crm.service.ContactService;
import com.frank.cloud.module.crm.service.ContractService;
import com.frank.cloud.module.crm.service.PermissionService;
import com.frank.cloud.module.crm.util.CrmPermissionUtils;
import com.frank.cloud.module.enums.CrmBizTypeEnum;
import com.frank.cloud.module.enums.CrmPermissionLevelEnum;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.anyMatch;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CRM_PERMISSION_CREATE_FAIL;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CRM_PERMISSION_DENIED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CRM_PERMISSION_MODEL_TRANSFER_FAIL_OWNER_USER_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CRM_PERMISSION_NOT_EXISTS;
import static com.frank.cloud.module.enums.CrmPermissionLevelEnum.isOwner;

@Service
public class PermissionServiceImpl implements PermissionService {

    @Resource
    private PermissionMapper permissionMapper;

    @Resource
    @Lazy
    private ContactService contactService;

    @Resource
    @Lazy
    private BusinessService businessService;

    @Resource
    @Lazy
    private ContractService contractService;

    @Resource
    private AdminUserApi adminUserApi;

    /**
     * 创建数据权限
     *
     * @param createReqBO 数据权限创建请求
     * @return 数据权限 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createPermission(PermissionCreateReqBO createReqBO) {
        return createPermission0(createReqBO);
    }

    /**
     * 批量创建数据权限
     *
     * @param createReqBOs 创建数据权限请求
     */
    @Override
    public void createPermissionBatch(List<PermissionCreateReqBO> createReqBOs) {
        validatePermissionNotExists(createReqBOs);
        // 1. 校验用户是否存在
        adminUserApi.validateUserList(convertSet(createReqBOs, PermissionCreateReqBO::getUserId)).checkError();

        // 2. 创建
        List<PermissionDO> permissions = BeanUtils.toBean(createReqBOs, PermissionDO.class);
        permissionMapper.insertBatch(permissions);
    }

    /**
     * 删除数据权限
     *
     * @param bizType 数据类型，关联 {@link CrmBizTypeEnum}
     * @param bizId   数据 Id，关联 {@link CrmBizTypeEnum} 对应模块 DO#getId()
     */
    @Override
    public void deletePermission(Integer bizType, Long bizId) {
        int deletedCount = permissionMapper.deletePermission(bizType, bizId);
        if (deletedCount == 0) {
            throw exception(CRM_PERMISSION_NOT_EXISTS);
        }
    }

    /**
     * 删除数据权限
     *
     * @param bizType 数据类型，关联 {@link CrmBizTypeEnum}
     * @param bizId   数据 Id，关联 {@link CrmBizTypeEnum} 对应模块 DO#getId()
     * @param level   数据权限级别，关联 {@link CrmPermissionLevelEnum}
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deletePermission(Integer bizType, Long bizId, Integer level) {
        // 校验存在
        List<PermissionDO> permissions = permissionMapper.selectListByBizTypeAndBizIdAndLevel(bizType, bizId, level);
        if (CollUtil.isEmpty(permissions)) {
            throw exception(CRM_PERMISSION_NOT_EXISTS);
        }

        // 删除数据权限
        permissionMapper.deleteByIds(convertSet(permissions, PermissionDO::getId));
    }

    /**
     * 数据权限转移
     *
     * @param transferReqBO 数据权限转移请求
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void transferPermission(PermissionTransferReqBO transferReqBO) {
        // 1. 校验数据权限：是否是负责人，只有负责人才可以转移
        PermissionDO oldPermission = permissionMapper.selectByBizTypeAndBizIdByUserId(transferReqBO.getBizType(), transferReqBO.getBizId(), transferReqBO.getUserId());
        String bizTypeName = CrmBizTypeEnum.getNameByType(transferReqBO.getBizType());
        // 并且不是超管
        if ((oldPermission == null || !isOwner(oldPermission.getLevel())) && !CrmPermissionUtils.isCrmAdmin()) {
            throw exception(CRM_PERMISSION_DENIED, bizTypeName);
        }
        // 1.1 校验转移对象是否已经是该负责人
        if (oldPermission != null && ObjUtil.equal(transferReqBO.getNewOwnerUserId(), oldPermission.getUserId())) {
            throw exception(CRM_PERMISSION_MODEL_TRANSFER_FAIL_OWNER_USER_EXISTS, bizTypeName);
        }
        // 1.2 校验新负责人是否存在
        adminUserApi.validateUserList(Collections.singletonList(transferReqBO.getNewOwnerUserId())).checkError();

        // 2. 修改新负责人的权限
        // 获得所有数据权限
        List<PermissionDO> permissions = permissionMapper.selectByBizTypeAndBizId(transferReqBO.getBizType(), transferReqBO.getBizId());
        PermissionDO permission = CollUtil.findOne(permissions, item -> ObjUtil.equal(item.getUserId(), transferReqBO.getNewOwnerUserId()));
        if (permission == null) {
            permissionMapper.insert(new PermissionDO().setBizType(transferReqBO.getBizType())
                    .setBizId(transferReqBO.getBizId()).setUserId(transferReqBO.getNewOwnerUserId())
                    .setLevel(CrmPermissionLevelEnum.OWNER.getLevel()));
        } else {
            permissionMapper.updateById(new PermissionDO().setId(permission.getId()).setLevel(CrmPermissionLevelEnum.OWNER.getLevel()));
        }

        // 3. 修改老负责人的权限
        if (transferReqBO.getOldOwnerPermissionLevel() != null) {
            permissionMapper.updateById(new PermissionDO().setId(oldPermission.getId()).setLevel(transferReqBO.getOldOwnerPermissionLevel()));
        } else {
            permissionMapper.deleteById(oldPermission.getId());
        }
    }

    /**
     * 校验是否有指定数据的操作权限
     *
     * @param bizType 数据类型，关联 {@link CrmBizTypeEnum}
     * @param bizId   数据 Id，关联 {@link CrmBizTypeEnum} 对应模块 DO#getId()
     * @param userId  用户 Id
     * @param level   权限级别
     * @return 是否有权限
     */
    @Override
    public boolean hasPermission(Integer bizType, Long bizId, Long userId, CrmPermissionLevelEnum level) {
        List<PermissionDO> permissionList = permissionMapper.selectByBizTypeAndBizId(bizType, bizId);
        return anyMatch(permissionList, permission ->
                ObjUtil.equal(permission.getUserId(), userId) && ObjUtil.equal(permission.getLevel(), level.getLevel()));
    }

    /**
     * 创建数据权限
     *
     * @param createReqBO 数据权限创建请求
     * @return 数据权限 Id
     */
    private Long createPermission0(PermissionCreateReqBO createReqBO) {
        validatePermissionNotExists(Collections.singletonList(createReqBO));
        // 1. 校验用户是否存在
        adminUserApi.validateUserList(Collections.singletonList(createReqBO.getUserId())).checkError();
        // 2. 插入权限
        PermissionDO permission = BeanUtils.toBean(createReqBO, PermissionDO.class);
        permissionMapper.insert(permission);
        return permission.getId();
    }

    /**
     * 校验数据权限是否存在
     *
     * @param createReqBOs 数据权限创建请求
     */
    private void validatePermissionNotExists(Collection<PermissionCreateReqBO> createReqBOs) {
        Set<Integer> bizTypes = convertSet(createReqBOs, PermissionCreateReqBO::getBizType);
        Set<Long> bizIds = convertSet(createReqBOs, PermissionCreateReqBO::getBizId);
        Set<Long> userIds = convertSet(createReqBOs, PermissionCreateReqBO::getUserId);
        Long count = permissionMapper.selectListByBiz(bizTypes, bizIds, userIds);
        if (count > 0) {
            throw exception(CRM_PERMISSION_CREATE_FAIL);
        }
    }
}
