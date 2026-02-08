package com.frank.cloud.module.system.service;

import java.util.Collection;
import java.util.Set;

import static java.util.Collections.singleton;

/**
 * 权限 Service 接口
 * 提供用户-角色、角色-菜单、角色-部门的关联权限处理
 */
public interface SystemPermissionService {

    /**
     * 获取角色拥有的菜单 Id
     *
     * @param roleId 角色 Id
     * @return 菜单 Id
     */
    default Set<Long> getRoleMenuListByRoleId(Long roleId) {
        return getRoleMenuListByRoleId(singleton(roleId));
    }

    /**
     * 获取角色拥有的菜单编号集合
     *
     * @param roleIds 角色编号数组
     * @return 菜单编号集合
     */
    Set<Long> getRoleMenuListByRoleId(Collection<Long> roleIds);

    /**
     * 赋予角色菜单
     *
     * @param roleId  角色 Id
     * @param menuIds 菜单 Ids
     */
    void assignRoleMenu(Long roleId, Set<Long> menuIds);

    /**
     * 赋予角色数据权限
     *
     * @param roleId           角色 Id
     * @param dataScope        数据范围
     * @param dataScopeDeptIds 部门编号数组
     */
    void assignRoleDataScope(Long roleId, Integer dataScope, Set<Long> dataScopeDeptIds);

    /**
     * 设置用户角色
     *
     * @param userId  角色 Id
     * @param roleIds 角色 Ids 集合
     */
    void assignUserRole(Long userId, Set<Long> roleIds);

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

    /**
     * 获取用户拥有的角色编号集合
     *
     * @param userId 用户 Id
     * @return 角色编号集合
     */
    Set<Long> getUserRoleIdListByUserId(Long userId);

    /**
     * 处理菜单删除时，删除关联授权数据
     *
     * @param menuId 菜单 Id
     */
    void processMenuDeleted(Long menuId);
}
