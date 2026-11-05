package com.frank.cloud.module.system.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.extra.spring.SpringUtil;
import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.util.collection.CollectionUtils;
import com.frank.cloud.framework.datapermission.core.annotation.DataPermission;
import com.frank.cloud.module.api.dto.DeptDataPermissionRespDTO;
import com.frank.cloud.module.enums.DataScopeEnum;
import com.frank.cloud.module.system.entity.SystemMenuDO;
import com.frank.cloud.module.system.entity.SystemRoleDO;
import com.frank.cloud.module.system.entity.SystemRoleMenuDO;
import com.frank.cloud.module.system.entity.SystemUserRoleDO;
import com.frank.cloud.module.system.mapper.SystemRoleMenuMapper;
import com.frank.cloud.module.system.mapper.SystemUserRoleMapper;
import com.frank.cloud.module.system.service.SystemDeptService;
import com.frank.cloud.module.system.service.SystemMenuService;
import com.frank.cloud.module.system.service.SystemPermissionService;
import com.frank.cloud.module.system.service.SystemRoleService;
import com.frank.cloud.module.system.service.SystemUserService;
import com.frank.cloud.module.system.utils.RedisKeyConstants;
import com.google.common.base.Suppliers;
import com.google.common.collect.Sets;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.framework.common.util.json.JsonUtils.toJsonString;

@Slf4j
@Service
public class SystemPermissionServiceImpl implements SystemPermissionService {

    @Resource
    private SystemUserRoleMapper userRoleMapper;

    @Resource
    private SystemRoleMenuMapper roleMenuMapper;

    @Resource
    private SystemRoleService roleService;

    @Resource
    private SystemMenuService menuService;

    @Resource
    private SystemUserService userService;

    @Resource
    private SystemDeptService deptService;

    /**
     * 判断用户是否有权限（任意一个权限即可）
     *
     * @param userId      用户 Id
     * @param permissions 权限数组
     * @return 是否有权限
     */
    @Override
    public boolean hasAnyPermissions(Long userId, String... permissions) {
        // 如果为空，说明已经有权限
        if (ArrayUtil.isEmpty(permissions)) {
            return true;
        }

        // 获取当前登录的角色。如果为空，说明没有权限
        List<SystemRoleDO> roles = getEnableUserRoleListByUserIdFromCache(userId);
        if (CollUtil.isEmpty(roles)) {
            return false;
        }

        // 情况一：遍历判断每个权限，如果有一个满足，说明有权限
        for (String permission : permissions) {
            if (hasAnyPermission(roles, permission)) {
                return true;
            }
        }

        // 情况二：如果是超级管理员，也说明有权限
        return roleService.hasAnySuperAdmin(convertSet(roles, SystemRoleDO::getId));
    }

    /**
     * 判断用户是否有某个角色（任意一个角色即可）
     *
     * @param userId 用户 Id
     * @param roles  角色数组
     * @return 用户是否有某个角色
     */
    @Override
    public boolean hasAnyRoles(Long userId, String... roles) {
        // 如果为空，说明已经有权限
        if (ArrayUtil.isEmpty(roles)) {
            return true;
        }

        // 获取当前登录的角色。如果为空，说明没有权限
        List<SystemRoleDO> roleList = getEnableUserRoleListByUserIdFromCache(userId);
        if (CollUtil.isEmpty(roleList)) {
            return false;
        }

        // 判断是否有角色
        Set<String> userRoles = convertSet(roleList, SystemRoleDO::getCode);
        return CollUtil.containsAny(userRoles, Sets.newHashSet(roles));
    }

    /**
     * 获取角色拥有的菜单 Ids
     *
     * @param roleIds 角色 Id 集合
     * @return 菜单 Ids
     */
    @Override
    public Set<Long> getRoleMenuListByRoleId(Collection<Long> roleIds) {
        if (CollUtil.isEmpty(roleIds)) {
            return Collections.emptySet();
        }

        // 如果是管理员的情况下，获取全部菜单编号
        if (roleService.hasAnySuperAdmin(roleIds)) {
            return convertSet(menuService.getMenuList(), SystemMenuDO::getId);
        }
        // 如果是非管理员的情况下，获取拥有的菜单编号
        return convertSet(roleMenuMapper.selectListByRoleId(roleIds), SystemRoleMenuDO::getMenuId);
    }

    /**
     * 赋予角色菜单
     *
     * @param roleId  角色 Id
     * @param menuIds 菜单 Ids
     */
    @Override
    @DSTransactional // 多数据源，使用 @DSTransactional 保证本地事务，以及数据源的切换
    @Caching(evict = {
            @CacheEvict(value = RedisKeyConstants.MENU_ROLE_ID_LIST, allEntries = true),
            @CacheEvict(value = RedisKeyConstants.PERMISSION_MENU_ID_LIST, allEntries = true)
    })
    public void assignRoleMenu(Long roleId, Set<Long> menuIds) {
        // 获取角色拥有菜单编号
        Set<Long> dbMenuIds = convertSet(roleMenuMapper.selectListByRoleId(roleId), SystemRoleMenuDO::getMenuId);
        // 计算新增和删除的菜单编号
        Set<Long> menuIdList = CollUtil.emptyIfNull(menuIds);
        Collection<Long> createMenuIds = CollUtil.subtract(menuIdList, dbMenuIds);
        Collection<Long> deleteMenuIds = CollUtil.subtract(dbMenuIds, menuIdList);
        // 执行新增和删除。对于已经授权的菜单，不用做任何处理
        if (CollUtil.isNotEmpty(createMenuIds)) {
            roleMenuMapper.insertBatch(CollectionUtils.convertList(createMenuIds, menuId -> {
                SystemRoleMenuDO entity = new SystemRoleMenuDO();
                entity.setRoleId(roleId).setMenuId(menuId);
                return entity;
            }));
        }
        if (CollUtil.isNotEmpty(deleteMenuIds)) {
            roleMenuMapper.deleteListByRoleIdAndMenuIds(roleId, deleteMenuIds);
        }
    }

    /**
     * 赋予角色数据权限
     *
     * @param roleId           角色 Id
     * @param dataScope        数据范围
     * @param dataScopeDeptIds 部门 Id 集合
     */
    @Override
    public void assignRoleDataScope(Long roleId, Integer dataScope, Set<Long> dataScopeDeptIds) {
        roleService.updateRoleDataScope(roleId, dataScope, dataScopeDeptIds);
    }

    /**
     * 赋予用户角色
     *
     * @param userId  用户 Id
     * @param roleIds 角色 Ids
     */
    @Override
    @DSTransactional // 多数据源，使用 @DSTransactional 保证本地事务，以及数据源的切换
    @CacheEvict(value = RedisKeyConstants.USER_ROLE_ID_LIST, key = "#userId")
    public void assignUserRole(Long userId, Set<Long> roleIds) {
        // 获取角色拥有角色编号
        Set<Long> dbRoleIds = convertSet(userRoleMapper.selectListByUserId(userId), SystemUserRoleDO::getRoleId);
        // 计算新增和删除的角色编号
        Set<Long> roleIdList = CollUtil.emptyIfNull(roleIds);
        Collection<Long> createRoleIds = CollUtil.subtract(roleIdList, dbRoleIds);
        Collection<Long> deleteMenuIds = CollUtil.subtract(dbRoleIds, roleIdList);
        // 执行新增和删除。对于已经授权的角色，不用做任何处理
        if (!CollectionUtil.isEmpty(createRoleIds)) {
            userRoleMapper.insertBatch(CollectionUtils.convertList(createRoleIds, roleId -> {
                SystemUserRoleDO entity = new SystemUserRoleDO();
                entity.setUserId(userId).setRoleId(roleId);
                return entity;
            }));
        }
        if (!CollectionUtil.isEmpty(deleteMenuIds)) {
            userRoleMapper.deleteListByUserIdAndRoleIdIds(userId, deleteMenuIds);
        }
    }

    /**
     * 处理用户删除时，删除关联授权数据
     *
     * @param userId 用户 Id
     */
    @Override
    @CacheEvict(value = RedisKeyConstants.USER_ROLE_ID_LIST, key = "#userId")
    public void processUserDeleted(Long userId) {
        userRoleMapper.deleteListByUserId(userId);
    }

    /**
     * 处理角色删除时，删除关联授权数据
     *
     * @param roleId 角色 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @Caching(evict = {
            // allEntries 清空所有缓存，此处无法方便获取 roleId 对应的 menu 缓存
            @CacheEvict(value = RedisKeyConstants.MENU_ROLE_ID_LIST, allEntries = true),
            @CacheEvict(value = RedisKeyConstants.USER_ROLE_ID_LIST, allEntries = true)
    })
    public void processRoleDeleted(Long roleId) {
        // 标记删除 UserRole
        userRoleMapper.deleteListByRoleId(roleId);
        // 标记删除 RoleMenu
        roleMenuMapper.deleteListByRoleId(roleId);
    }

    /**
     * 获取管理员拥有的角色 Ids
     *
     * @param userId 用户 Id
     * @return 角色 Ids
     */
    @Override
    public Set<Long> getUserRoleIdListByUserId(Long userId) {
        return convertSet(userRoleMapper.selectListByUserId(userId), SystemUserRoleDO::getRoleId);
    }

    /**
     * 获取拥有多个角色的用户 Ids
     *
     * @param roleIds 角色 Id 集合
     * @return 用户 Ids
     */
    @Override
    public Set<Long> getUserRoleIdListByRoleId(Collection<Long> roleIds) {
        return convertSet(userRoleMapper.selectListByRoleIds(roleIds), SystemUserRoleDO::getUserId);
    }

    /**
     * 处理菜单删除时，删除关联授权数据
     *
     * @param menuId 菜单 Id
     */
    @Override
    @CacheEvict(value = RedisKeyConstants.MENU_ROLE_ID_LIST, key = "#menuId")
    public void processMenuDeleted(Long menuId) {
        roleMenuMapper.deleteListByMenuId(menuId);
    }

    /**
     * 从缓存中获取用户拥有的角色 Ids
     *
     * @param userId 用户 Id
     * @return 角色 Ids
     */
    @Override
    @Cacheable(value = RedisKeyConstants.USER_ROLE_ID_LIST, key = "#userId")
    public Set<Long> getUserRoleIdListByUserIdFromCache(Long userId) {
        return getUserRoleIdListByUserId(userId);
    }

    /**
     * 从缓存中获取拥有指定菜单的角色 Ids
     *
     * @param menuId 菜单 Id
     * @return 角色 Ids
     */
    @Override
    @Cacheable(value = RedisKeyConstants.MENU_ROLE_ID_LIST, key = "#menuId")
    public Set<Long> getMenuRoleIdListByMenuIdFromCache(Long menuId) {
        return convertSet(roleMenuMapper.selectListByMenuId(menuId), SystemRoleMenuDO::getRoleId);
    }

    /**
     * 获取用户的部门数据权限
     *
     * @param userId 用户 Id
     * @return 部门数据权限
     */
    @Override
    @DataPermission(enable = false) // 关闭数据权限，不然就会出现递归获取数据权限的问题
    public DeptDataPermissionRespDTO getDeptDataPermission(Long userId) {
        // 获取用户的角色
        List<SystemRoleDO> roles = getEnableUserRoleListByUserIdFromCache(userId);

        // 如果角色为空，则只能查看自己
        DeptDataPermissionRespDTO result = new DeptDataPermissionRespDTO();
        if (CollUtil.isEmpty(roles)) {
            result.setSelf(true);
            return result;
        }

        // 获取用户的部门编号的缓存，通过 Guava 的 Suppliers 惰性求值，即有且仅有第一次发起 DB 的查询
        Supplier<Long> userDeptId = Suppliers.memoize(() -> userService.getUser(userId).getDeptId());
        // 遍历每个角色，计算
        for (SystemRoleDO role : roles) {
            // 为空时，跳过
            if (role.getDataScope() == null) {
                continue;
            }
            // 情况一，ALL
            if (Objects.equals(role.getDataScope(), DataScopeEnum.ALL.getScope())) {
                result.setAll(true);
                continue;
            }
            // 情况二，DEPT_CUSTOM
            if (Objects.equals(role.getDataScope(), DataScopeEnum.DEPT_CUSTOM.getScope())) {
                CollUtil.addAll(result.getDeptIds(), role.getDataScopeDeptIds());
                // 自定义可见部门时，保证可以看到自己所在的部门。否则，一些场景下可能会有问题。
                // 例如说，登录时，基于 t_user 的 username 查询会可能被 dept_id 过滤掉
                CollectionUtils.addIfNotNull(result.getDeptIds(), userDeptId.get());
                continue;
            }
            // 情况三，DEPT_ONLY
            if (Objects.equals(role.getDataScope(), DataScopeEnum.DEPT_ONLY.getScope())) {
                CollectionUtils.addIfNotNull(result.getDeptIds(), userDeptId.get());
                continue;
            }
            // 情况四，DEPT_DEPT_AND_CHILD
            if (Objects.equals(role.getDataScope(), DataScopeEnum.DEPT_AND_CHILD.getScope())) {
                Long deptId = userDeptId.get();
                if (deptId == null) {
                    continue;
                }
                CollUtil.addAll(result.getDeptIds(), deptService.getChildDeptIdListFromCache(deptId));
                // 添加本身部门编号
                CollUtil.addAll(result.getDeptIds(), deptId);
                continue;
            }
            // 情况五，SELF
            if (Objects.equals(role.getDataScope(), DataScopeEnum.SELF.getScope())) {
                result.setSelf(true);
                continue;
            }
            // 未知情况，error log 即可
            log.error("[getDeptDataPermission][LoginUser({}) role({}) 无法处理]", userId, toJsonString(result));
        }
        return result;
    }

    /**
     * 获取用户拥有的开启状态的角色
     *
     * @param userId 用户 Id
     * @return 用户拥有的角色
     */
    List<SystemRoleDO> getEnableUserRoleListByUserIdFromCache(Long userId) {
        // 获取用户拥有的角色 Id
        Set<Long> roleIds = getSelf().getUserRoleIdListByUserIdFromCache(userId);
        // 获取角色数组，并移除被禁用的
        List<SystemRoleDO> roles = roleService.getRoleListFromCache(roleIds);
        roles.removeIf(role -> !CommonStatusEnum.ENABLE.getStatus().equals(role.getStatus()));
        return roles;
    }

    /**
     * 判断角色是否拥有该 permission 权限
     *
     * @param roles      角色数组
     * @param permission 权限标识
     * @return 角色是否拥有权限
     */
    private boolean hasAnyPermission(List<SystemRoleDO> roles, String permission) {
        List<Long> menuIds = menuService.getMenuIdListByPermissionFromCache(permission);
        // 采用严格模式：如果权限找不到对应的 Menu，认为没有权限
        if (CollUtil.isEmpty(menuIds)) {
            return false;
        }

        // 判断是否有权限
        Set<Long> roleIds = convertSet(roles, SystemRoleDO::getId);
        for (Long menuId : menuIds) {
            // 获取拥有该菜单的角色 Ids
            Set<Long> menuRoleIds = getSelf().getMenuRoleIdListByMenuIdFromCache(menuId);
            // 如果有交集，说明有权限
            if (CollUtil.containsAny(menuRoleIds, roleIds)) {
                return true;
            }
        }
        return false;
    }

    /**
     * 获取自身的代理对象，解决 AOP 生效问题
     *
     * @return 自己
     */
    private SystemPermissionServiceImpl getSelf() {
        return SpringUtil.getBean(getClass());
    }
}
