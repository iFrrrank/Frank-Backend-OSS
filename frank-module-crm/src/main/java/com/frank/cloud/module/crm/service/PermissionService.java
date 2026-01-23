package com.frank.cloud.module.crm.service;

import com.frank.cloud.module.crm.entity.bo.PermissionCreateReqBO;

import javax.validation.Valid;

public interface PermissionService {

    /**
     * 创建数据权限
     *
     * @param createReqBO 创建数据权限请求
     * @return 数据权限 Id
     */
    Long createPermission(@Valid PermissionCreateReqBO createReqBO);
}
