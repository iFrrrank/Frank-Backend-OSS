package com.frank.cloud.module.system.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.system.entity.SystemPostDO;
import com.frank.cloud.module.system.entity.vo.SystemPostPageReqVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

@Mapper
public interface SystemPostMapper extends BaseMapperX<SystemPostDO> {

    default SystemPostDO selectByName(String name) {
        return selectOne(SystemPostDO::getName, name);
    }

    default SystemPostDO selectByCode(String code) {
        return selectOne(SystemPostDO::getCode, code);
    }

    default List<SystemPostDO> selectList(Collection<Long> ids, Collection<Integer> statuses) {
        return selectList(new LambdaQueryWrapperX<SystemPostDO>()
                .inIfPresent(SystemPostDO::getId, ids)
                .inIfPresent(SystemPostDO::getStatus, statuses));
    }

    default PageResult<SystemPostDO> selectPage(SystemPostPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SystemPostDO>()
                .likeIfPresent(SystemPostDO::getCode, reqVO.getCode())
                .likeIfPresent(SystemPostDO::getName, reqVO.getName())
                .eqIfPresent(SystemPostDO::getStatus, reqVO.getStatus())
                .orderByDesc(SystemPostDO::getId));
    }
}
