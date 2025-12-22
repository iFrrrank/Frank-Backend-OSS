package com.frank.cloud.module.system.service.impl;

import com.frank.cloud.module.system.mapper.RoleMenuMapper;
import com.frank.cloud.module.system.mapper.UserRoleMapper;
import com.frank.cloud.module.system.service.PermissionService;
import com.frank.cloud.module.system.utils.RedisKeyConstants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

@Slf4j
@Service
public class PermissionServiceImpl implements PermissionService {

    @Resource
    private UserRoleMapper userRoleMapper;

    @Resource
    private RoleMenuMapper roleMenuMapper;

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
}
