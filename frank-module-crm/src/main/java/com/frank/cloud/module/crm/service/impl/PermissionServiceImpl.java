package com.frank.cloud.module.crm.service.impl;

import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.crm.entity.PermissionDO;
import com.frank.cloud.module.crm.entity.bo.PermissionCreateReqBO;
import com.frank.cloud.module.crm.mapper.PermissionMapper;
import com.frank.cloud.module.crm.service.BusinessService;
import com.frank.cloud.module.crm.service.ContactService;
import com.frank.cloud.module.crm.service.ContractService;
import com.frank.cloud.module.crm.service.PermissionService;
import com.frank.cloud.module.enums.CrmBizTypeEnum;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.Collections;
import java.util.Set;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CRM_PERMISSION_CREATE_FAIL;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CRM_PERMISSION_NOT_EXISTS;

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
