package com.frank.cloud.framework.security.core.service;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.frank.cloud.framework.common.core.KeyValue;
import com.frank.cloud.framework.security.core.LoginUser;
import com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils;
import com.frank.cloud.module.api.PermissionCommonApi;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import lombok.AllArgsConstructor;
import lombok.SneakyThrows;
import org.jetbrains.annotations.NotNull;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import static com.frank.cloud.framework.common.util.cache.CacheUtils.buildCache;
import static com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

/**
 * 默认的 {@link SecurityFrameworkService} 实现类
 */
@AllArgsConstructor
public class SecurityFrameworkServiceImpl implements SecurityFrameworkService {

    private final PermissionCommonApi permissionApi;

    /**
     * 针对 {@link #hasAnyRoles(String...)} 的缓存
     */
    private final LoadingCache<KeyValue<Long, List<String>>, Boolean> hasAnyRolesCache = buildCache(
            // 过期时间 1 分钟
            Duration.ofMinutes(1L),
            new CacheLoader<KeyValue<Long, List<String>>, Boolean>() {
                @NotNull
                @Override
                public Boolean load(KeyValue<Long, List<String>> key) {
                    return permissionApi.hasAnyRoles(key.getKey(), key.getValue().toArray(new String[0])).getCheckedData();
                }
            });

    /**
     * 针对 {@link #hasAnyPermissions(String...)} 的缓存
     */
    private final LoadingCache<KeyValue<Long, List<String>>, Boolean> hasAnyPermissionsCache = buildCache(
            // 过期时间 1 分钟
            Duration.ofMinutes(1L),
            new CacheLoader<KeyValue<Long, List<String>>, Boolean>() {
                @NotNull
                @Override
                public Boolean load(@NotNull KeyValue<Long, List<String>> key) {
                    String permsStr = StrUtil.join(",", key.getValue());
                    return permissionApi.hasAnyPermissions(key.getKey(), permsStr).getCheckedData();
                }
            });

    /**
     * 判断是否有权限
     *
     * @param permission 权限
     * @return 是否有权限
     */
    @Override
    public boolean hasPermission(String permission) {
        return hasAnyPermissions(permission);
    }

    /**
     * 判断是否有权限，任意一个即可
     *
     * @param permissions 权限
     * @return 是否有权限
     */
    @Override
    @SneakyThrows
    public boolean hasAnyPermissions(String... permissions) {
        return hasAnyPermissionsCache.get(new KeyValue<>(getLoginUserId(), Arrays.asList(permissions)));
    }

    /**
     * 判断是否有角色
     * 注意，角色使用的是 SysRoleDO 的 code 标识
     *
     * @param role 角色
     * @return 是否有角色
     */
    @Override
    public boolean hasRole(String role) {
        return hasAnyRoles(role);
    }

    /**
     * 判断是否有角色，任意一个即可
     *
     * @param roles 角色数组
     * @return 是否有角色
     */
    @Override
    @SneakyThrows
    public boolean hasAnyRoles(String... roles) {
        return hasAnyRolesCache.get(new KeyValue<>(getLoginUserId(), Arrays.asList(roles)));
    }

    /**
     * 判断是否有授权
     *
     * @param scope 授权
     * @return 是否有授权
     */
    @Override
    public boolean hasScope(String scope) {
        return hasAnyScopes(scope);
    }

    /**
     * 判断是否有授权范围，任一个即可
     *
     * @param scope 授权范围数组
     * @return 是否有授权范围
     */
    @Override
    public boolean hasAnyScopes(String... scope) {
        LoginUser user = SecurityFrameworkUtils.getLoginUser();
        if (user == null) {
            return false;
        }
        return CollUtil.containsAny(user.getScopes(), Arrays.asList(scope));
    }
}
