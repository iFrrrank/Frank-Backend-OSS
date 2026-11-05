package com.frank.cloud.module.system.service;

import com.frank.cloud.module.api.dto.DeptDataPermissionRespDTO;

import java.util.Collection;
import java.util.Set;

import static java.util.Collections.singleton;

public interface SystemPermissionService {

    /**
     * 判断用户是否有权限（任意一个权限即可）
     *
     * @param userId      用户 Id
     * @param permissions 权限数组
     * @return 是否有权限
     */
    boolean hasAnyPermissions(Long userId, String... permissions);

    /**
     * 判断用户是否有某个角色（任意一个角色即可）
     *
     * @param userId 用户 Id
     * @param roles  角色数组
     * @return 用户是否有某个角色
     */
    boolean hasAnyRoles(Long userId, String... roles);

    /**
     * 获取角色拥有的菜单 Ids
     *
     * @param roleId 角色 Id
     * @return 菜单 Ids
     */
    default Set<Long> getRoleMenuListByRoleId(Long roleId) {
        return getRoleMenuListByRoleId(singleton(roleId));
    }

    /**
     * 获取角色拥有的菜单 Ids
     *
     * @param roleIds 角色 Id 集合
     * @return 菜单 Ids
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
     * @param dataScopeDeptIds 部门 Id 集合
     */
    void assignRoleDataScope(Long roleId, Integer dataScope, Set<Long> dataScopeDeptIds);

    /**
     * 赋予用户角色
     *
     * @param userId  用户 Id
     * @param roleIds 角色 Ids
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
     * 获取管理员拥有的角色 Ids
     *
     * @param userId 用户 Id
     * @return 角色 Ids
     */
    Set<Long> getUserRoleIdListByUserId(Long userId);

    /**
     * 获取拥有多个角色的用户 Ids
     *
     * @param roleIds 角色 Id 集合
     * @return 用户 Ids
     */
    Set<Long> getUserRoleIdListByRoleId(Collection<Long> roleIds);

    /**
     * 处理菜单删除时，删除关联授权数据
     *
     * @param menuId 菜单 Id
     */
    void processMenuDeleted(Long menuId);

    /**
     * 从缓存中获取用户拥有的角色 Ids
     *
     * @param userId 用户 Id
     * @return 角色 Ids
     */
    Set<Long> getUserRoleIdListByUserIdFromCache(Long userId);

    /**
     * 从缓存中获取拥有指定菜单的角色 Ids
     *
     * @param menuId 菜单 Id
     * @return 角色 Ids
     */
    Set<Long> getMenuRoleIdListByMenuIdFromCache(Long menuId);

    /**
     * 获取用户的部门数据权限
     *
     * @param userId 用户 Id
     * @return 部门数据权限
     */
    DeptDataPermissionRespDTO getDeptDataPermission(Long userId);
}
