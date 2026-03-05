package com.frank.cloud.module.system.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.module.system.entity.SystemUserRoleDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

@Mapper
public interface SystemUserRoleMapper extends BaseMapperX<SystemUserRoleDO> {

    default void deleteListByUserId(Long userId) {
        delete(new LambdaQueryWrapper<SystemUserRoleDO>().eq(SystemUserRoleDO::getUserId, userId));
    }

    default void deleteListByRoleId(Long roleId) {
        delete(new LambdaQueryWrapper<SystemUserRoleDO>().eq(SystemUserRoleDO::getRoleId, roleId));
    }

    default List<SystemUserRoleDO> selectListByUserId(Long userId) {
        return selectList(SystemUserRoleDO::getUserId, userId);
    }

    default void deleteListByUserIdAndRoleIdIds(Long userId, Collection<Long> roleIds) {
        delete(new LambdaQueryWrapper<SystemUserRoleDO>()
                .eq(SystemUserRoleDO::getUserId, userId)
                .in(SystemUserRoleDO::getRoleId, roleIds));
    }

    default List<SystemUserRoleDO> selectListByRoleIds(Collection<Long> roleIds) {
        return selectList(SystemUserRoleDO::getRoleId, roleIds);
    }
}
