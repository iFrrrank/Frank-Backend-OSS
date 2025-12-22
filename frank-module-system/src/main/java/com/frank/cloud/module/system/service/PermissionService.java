package com.frank.cloud.module.system.service;

/**
 * 权限 Service 接口
 * 提供用户-角色、角色-菜单、角色-部门的关联权限处理
 */
public interface PermissionService {

    /**
     * 处理用户删除时，删除关联授权数据
     *
     * @param userId 用户 Id
     */
    void processUserDeleted(Long userId);

    /**
     * 处理角色删除时，删除关联授权数据
     *
     * @param roleId 角色 Id
     */
    void processRoleDeleted(Long roleId);
}
