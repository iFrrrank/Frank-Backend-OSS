package com.frank.cloud.module.system.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.system.entity.SystemRoleDO;
import com.frank.cloud.module.system.entity.vo.SystemRolePageReqVO;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.lang.Nullable;

import java.util.Collection;
import java.util.List;

@Mapper
public interface SystemRoleMapper extends BaseMapperX<SystemRoleDO> {

    default SystemRoleDO selectByName(String name) {
        return selectOne(SystemRoleDO::getName, name);
    }

    default SystemRoleDO selectByCode(String code) {
        return selectOne(SystemRoleDO::getCode, code);
    }

    default PageResult<SystemRoleDO> selectPage(SystemRolePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SystemRoleDO>()
                .likeIfPresent(SystemRoleDO::getName, reqVO.getName())
                .likeIfPresent(SystemRoleDO::getCode, reqVO.getCode())
                .eqIfPresent(SystemRoleDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(BaseDO::getCreateTime, reqVO.getCreateTime())
                .orderByAsc(SystemRoleDO::getSort));
    }

    default List<SystemRoleDO> selectListByStatus(@Nullable Collection<Integer> statuses) {
        return selectList(SystemRoleDO::getStatus, statuses);
    }
}
