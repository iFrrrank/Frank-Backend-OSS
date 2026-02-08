package com.frank.cloud.module.system.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.frank.cloud.framework.common.util.collection.CollectionUtils;
import com.frank.cloud.module.system.entity.SystemMenuDO;
import com.frank.cloud.module.system.entity.SystemRoleMenuDO;
import com.frank.cloud.module.system.entity.SystemUserRoleDO;
import com.frank.cloud.module.system.mapper.SystemRoleMenuMapper;
import com.frank.cloud.module.system.mapper.SystemUserRoleMapper;
import com.frank.cloud.module.system.service.SystemMenuService;
import com.frank.cloud.module.system.service.SystemPermissionService;
import com.frank.cloud.module.system.service.SystemRoleService;
import com.frank.cloud.module.system.utils.RedisKeyConstants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.Collections;
import java.util.Set;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;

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

    /**
     * 获取角色拥有的菜单编号集合
     *
     * @param roleIds 角色编号数组
     * @return 菜单编号集合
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
    @CacheEvict(value = RedisKeyConstants.MENU_ROLE_ID_LIST, allEntries = true)
    // allEntries 清空所有缓存，主要一次更新涉及到的 menuIds 较多，反倒批量会更快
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
     * @param dataScopeDeptIds 部门编号数组
     */
    @Override
    public void assignRoleDataScope(Long roleId, Integer dataScope, Set<Long> dataScopeDeptIds) {
        roleService.updateRoleDataScope(roleId, dataScope, dataScopeDeptIds);
    }

    /**
     * 设置用户角色
     *
     * @param userId  角色 Id
     * @param roleIds 角色 Ids 集合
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
     * 获取用户拥有的角色编号集合
     *
     * @param userId 用户 Id
     * @return 角色编号集合
     */
    @Override
    public Set<Long> getUserRoleIdListByUserId(Long userId) {
        return convertSet(userRoleMapper.selectListByUserId(userId), SystemUserRoleDO::getRoleId);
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
}
