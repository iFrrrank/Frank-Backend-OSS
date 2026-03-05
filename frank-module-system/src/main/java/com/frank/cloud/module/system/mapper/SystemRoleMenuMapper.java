package com.frank.cloud.module.system.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.module.system.entity.SystemRoleMenuDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

@Mapper
public interface SystemRoleMenuMapper extends BaseMapperX<SystemRoleMenuDO> {

    default void deleteListByRoleId(Long roleId) {
        delete(new LambdaQueryWrapper<SystemRoleMenuDO>().eq(SystemRoleMenuDO::getRoleId, roleId));
    }

    default List<SystemRoleMenuDO> selectListByRoleId(Collection<Long> roleIds) {
        return selectList(SystemRoleMenuDO::getRoleId, roleIds);
    }

    default List<SystemRoleMenuDO> selectListByRoleId(Long roleId) {
        return selectList(SystemRoleMenuDO::getRoleId, roleId);
    }

    default void deleteListByRoleIdAndMenuIds(Long roleId, Collection<Long> menuIds) {
        delete(new LambdaQueryWrapper<SystemRoleMenuDO>()
                .eq(SystemRoleMenuDO::getRoleId, roleId)
                .in(SystemRoleMenuDO::getMenuId, menuIds));
    }

    default void deleteListByMenuId(Long menuId) {
        delete(new LambdaQueryWrapper<SystemRoleMenuDO>().eq(SystemRoleMenuDO::getMenuId, menuId));
    }

    default List<SystemRoleMenuDO> selectListByMenuId(Long menuId) {
        return selectList(SystemRoleMenuDO::getMenuId, menuId);
    }
}
