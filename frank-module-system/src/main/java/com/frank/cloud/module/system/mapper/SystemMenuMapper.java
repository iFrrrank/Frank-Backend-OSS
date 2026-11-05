package com.frank.cloud.module.system.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.system.entity.SystemMenuDO;
import com.frank.cloud.module.system.entity.vo.SystemMenuListReqVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SystemMenuMapper extends BaseMapperX<SystemMenuDO> {

    default SystemMenuDO selectByParentIdAndName(Long parentId, String name) {
        return selectOne(SystemMenuDO::getParentId, parentId, SystemMenuDO::getName, name);
    }

    default Long selectCountByParentId(Long parentId) {
        return selectCount(SystemMenuDO::getParentId, parentId);
    }

    default List<SystemMenuDO> selectList(SystemMenuListReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<SystemMenuDO>()
                .likeIfPresent(SystemMenuDO::getName, reqVO.getName())
                .eqIfPresent(SystemMenuDO::getStatus, reqVO.getStatus()));
    }

    default List<SystemMenuDO> selectListByPermission(String permission) {
        return selectList(SystemMenuDO::getPermission, permission);
    }

    default SystemMenuDO selectByComponentName(String componentName) {
        return selectOne(SystemMenuDO::getComponentName, componentName);
    }
}
