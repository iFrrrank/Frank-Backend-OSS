package com.frank.cloud.module.crm.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjUtil;
import com.frank.cloud.framework.common.util.collection.CollectionUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.api.dto.AdminUserRespDTO;
import com.frank.cloud.module.crm.entity.BusinessDO;
import com.frank.cloud.module.crm.entity.ContactDO;
import com.frank.cloud.module.crm.entity.ContractDO;
import com.frank.cloud.module.crm.entity.PermissionDO;
import com.frank.cloud.module.crm.entity.bo.PermissionCreateReqBO;
import com.frank.cloud.module.crm.entity.bo.PermissionTransferReqBO;
import com.frank.cloud.module.crm.entity.vo.PermissionSaveReqVO;
import com.frank.cloud.module.crm.entity.vo.PermissionUpdateReqVO;
import com.frank.cloud.module.crm.framework.permission.core.annotations.CrmPermission;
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
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.anyMatch;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.findFirst;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CRM_PERMISSION_CREATE_FAIL;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CRM_PERMISSION_CREATE_FAIL_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CRM_PERMISSION_DELETE_DENIED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CRM_PERMISSION_DELETE_FAIL;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CRM_PERMISSION_DELETE_SELF_PERMISSION_FAIL_EXIST_OWNER;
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
     * 创建数据权限
     *
     * @param reqVO  创建数据权限请求
     * @param userId 用户 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @CrmPermission(bizTypeValue = "#reqVO.bizType", bizId = "#reqVO.bizId", level = CrmPermissionLevelEnum.OWNER)
    public void createPermission(PermissionSaveReqVO reqVO, Long userId) {
        // 1. 创建数据权限
        createPermission0(BeanUtils.toBean(reqVO, PermissionCreateReqBO.class));

        // 2. 处理【同时添加至】的权限
        if (CollUtil.isEmpty(reqVO.getToBizTypes())) {
            return;
        }
        List<PermissionCreateReqBO> createPermissions = new ArrayList<>();
        buildContactPermissions(reqVO, userId, createPermissions);
        buildBusinessPermissions(reqVO, userId, createPermissions);
        buildContractPermissions(reqVO, userId, createPermissions);
        if (CollUtil.isEmpty(createPermissions)) {
            return;
        }
        createPermissionBatch(createPermissions);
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
     * 更新数据权限
     *
     * @param updateReqVO 更新数据权限请求
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updatePermission(PermissionUpdateReqVO updateReqVO) {
        // 1. 校验存在
        validatePermissionExists(updateReqVO.getIds());
        // 2. 更新
        List<PermissionDO> updateList = CollectionUtils.convertList(updateReqVO.getIds(), id -> new PermissionDO().setId(id).setLevel(updateReqVO.getLevel()));
        permissionMapper.updateBatch(updateList);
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
     * 批量删除数据权限
     *
     * @param ids    数据权限 Ids
     * @param userId 用户 Id
     */
    @Override
    public void deletePermissionBatch(Collection<Long> ids, Long userId) {
        List<PermissionDO> permissions = permissionMapper.selectByIds(ids);
        if (CollUtil.isEmpty(permissions)) {
            throw exception(CRM_PERMISSION_NOT_EXISTS);
        }
        // 校验：数据权限的模块数据编号是一致的不可能存在两个
        if (convertSet(permissions, PermissionDO::getBizId).size() > 1) {
            throw exception(CRM_PERMISSION_DELETE_FAIL);
        }
        // 校验操作人是否为负责人
        PermissionDO permission = permissionMapper.selectByBizAndUserId(permissions.get(0).getBizType(), permissions.get(0).getBizId(), userId);
        if (permission == null) {
            throw exception(CRM_PERMISSION_DELETE_DENIED);
        }
        if (!CrmPermissionLevelEnum.isOwner(permission.getLevel())) {
            throw exception(CRM_PERMISSION_DELETE_DENIED);
        }

        // 删除数据权限
        permissionMapper.deleteByIds(ids);
    }

    /**
     * 删除自己的数据权限
     *
     * @param id     数据权限 Id
     * @param userId 用户 Id
     */
    @Override
    public void deleteSelfPermission(Long id, Long userId) {
        // 校验数据存在且是自己
        PermissionDO permission = permissionMapper.selectByIdAndUserId(id, userId);
        if (permission == null) {
            throw exception(CRM_PERMISSION_NOT_EXISTS);
        }
        // 校验是否是负责人
        if (CrmPermissionLevelEnum.isOwner(permission.getLevel())) {
            throw exception(CRM_PERMISSION_DELETE_SELF_PERMISSION_FAIL_EXIST_OWNER);
        }

        // 删除
        permissionMapper.deleteById(id);
    }

    /**
     * 通过数据类型获取数据权限列表
     *
     * @param bizType 数据类型，关联 {@link CrmBizTypeEnum}
     * @param bizId   数据编号，关联 {@link CrmBizTypeEnum} 对应模块 DO#getId()
     * @return Crm 数据权限列表
     */
    @Override
    public List<PermissionDO> getPermissionListByBiz(Integer bizType, Long bizId) {
        return permissionMapper.selectByBizTypeAndBizId(bizType, bizId);
    }

    /**
     * 通过数据类型获取数据权限列表
     *
     * @param bizType 数据类型，关联 {@link CrmBizTypeEnum}
     * @param bizIds  数据编号，关联 {@link CrmBizTypeEnum} 对应模块 DO#getId()
     * @return Crm 数据权限列表
     */
    @Override
    public List<PermissionDO> getPermissionListByBiz(Integer bizType, Collection<Long> bizIds) {
        return permissionMapper.selectByBizTypeAndBizIds(bizType, bizIds);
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

    /**
     * 处理同时添加至联系人
     *
     * @param reqVO             添加至联系人请求
     * @param userId            操作人 Id
     * @param createPermissions 待添加权限列表
     */
    private void buildContactPermissions(PermissionSaveReqVO reqVO, Long userId, List<PermissionCreateReqBO> createPermissions) {
        // 1. 校验是否被同时添加
        Integer type = CrmBizTypeEnum.CRM_CONTACT.getType();
        if (!reqVO.getToBizTypes().contains(type)) {
            return;
        }
        // 2. 添加数据权限
        List<ContactDO> contactList = contactService.getContactListByCustomerIdOwnerUserId(reqVO.getBizId(), userId);
        contactList.forEach(item -> createBizTypePermissions(reqVO, type, item.getId(), item.getName(), createPermissions));
    }

    /**
     * 处理同时添加至商机
     *
     * @param reqVO             添加至商机请求
     * @param userId            操作人 Id
     * @param createPermissions 待添加权限列表
     */
    private void buildBusinessPermissions(PermissionSaveReqVO reqVO, Long userId, List<PermissionCreateReqBO> createPermissions) {
        // 1. 校验是否被同时添加
        Integer type = CrmBizTypeEnum.CRM_BUSINESS.getType();
        if (!reqVO.getToBizTypes().contains(type)) {
            return;
        }
        // 2. 添加数据权限
        List<BusinessDO> businessList = businessService.getBusinessListByCustomerIdOwnerUserId(reqVO.getBizId(), userId);
        businessList.forEach(item -> createBizTypePermissions(reqVO, type, item.getId(), item.getName(), createPermissions));
    }

    /**
     * 处理同时添加至合同
     *
     * @param reqVO             添加至合同请求
     * @param userId            操作人 Id
     * @param createPermissions 待添加权限列表
     */
    private void buildContractPermissions(PermissionSaveReqVO reqVO, Long userId, List<PermissionCreateReqBO> createPermissions) {
        // 1. 校验是否被同时添加
        Integer type = CrmBizTypeEnum.CRM_CONTRACT.getType();
        if (!reqVO.getToBizTypes().contains(type)) {
            return;
        }
        // 2. 添加数据权限
        List<ContractDO> contractList = contractService.getContractListByCustomerIdOwnerUserId(reqVO.getBizId(), userId);
        contractList.forEach(item -> createBizTypePermissions(reqVO, type, item.getId(), item.getName(), createPermissions));
    }

    /**
     * 创建业务类型数据权限
     *
     * @param reqVO             创建业务类型数据权限请求
     * @param type              业务类型
     * @param bizId             业务类型 Id
     * @param name              业务类型名称
     * @param createPermissions 数据权限创建列表
     */
    private void createBizTypePermissions(PermissionSaveReqVO reqVO, Integer type, Long bizId, String name, List<PermissionCreateReqBO> createPermissions) {
        AdminUserRespDTO user = adminUserApi.getUser(reqVO.getUserId()).getCheckedData();
        // 1. 需要考虑，被添加人，是不是应该有对应的权限了；
        PermissionDO permission = hasAnyPermission(type, bizId, reqVO.getUserId());
        if (ObjUtil.isNotNull(permission)) {
            throw exception(CRM_PERMISSION_CREATE_FAIL_EXISTS, user.getNickname(), CrmBizTypeEnum.getNameByType(type), name, CrmPermissionLevelEnum.getNameByLevel(permission.getLevel()));
        }
        // 2. 添加数据权限
        createPermissions.add(new PermissionCreateReqBO().setBizType(type).setBizId(bizId).setUserId(reqVO.getUserId()).setLevel(reqVO.getLevel()));
    }

    /**
     * 是否有权限
     *
     * @param bizType 业务类型
     * @param bizId   业务类型 Id
     * @param userId  用户 Id
     * @return 数据权限
     */
    public PermissionDO hasAnyPermission(Integer bizType, Long bizId, Long userId) {
        List<PermissionDO> permissionList = permissionMapper.selectByBizTypeAndBizId(bizType, bizId);
        return findFirst(permissionList, permission -> ObjUtil.equal(permission.getUserId(), userId));
    }

    /**
     * 校验数据权限是否存在
     *
     * @param ids 数据权限 Ids
     */
    private void validatePermissionExists(Collection<Long> ids) {
        List<PermissionDO> permissionList = permissionMapper.selectByIds(ids);
        if (ObjUtil.notEqual(permissionList.size(), ids.size())) {
            throw exception(CRM_PERMISSION_NOT_EXISTS);
        }
    }
}
