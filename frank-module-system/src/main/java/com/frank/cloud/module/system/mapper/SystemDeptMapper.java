package com.frank.cloud.module.system.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.system.entity.SystemDeptDO;
import com.frank.cloud.module.system.entity.vo.SystemDeptListReqVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

@Mapper
public interface SystemDeptMapper extends BaseMapperX<SystemDeptDO> {

    default List<SystemDeptDO> selectListByParentId(Collection<Long> parentIds) {
        return selectList(SystemDeptDO::getParentId, parentIds);
    }

    default SystemDeptDO selectByParentIdAndName(Long parentId, String name) {
        return selectOne(SystemDeptDO::getParentId, parentId, SystemDeptDO::getName, name);
    }

    default Long selectCountByParentId(Long parentId) {
        return selectCount(SystemDeptDO::getParentId, parentId);
    }

    default List<SystemDeptDO> selectList(SystemDeptListReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<SystemDeptDO>()
                .likeIfPresent(SystemDeptDO::getName, reqVO.getName())
                .eqIfPresent(SystemDeptDO::getStatus, reqVO.getStatus()));
    }

    default List<SystemDeptDO> selectListByLeaderUserId(Long id) {
        return selectList(SystemDeptDO::getLeaderUserId, id);
    }
}
