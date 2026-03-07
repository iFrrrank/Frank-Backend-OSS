package com.frank.cloud.module.system.mapper;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.system.entity.SystemUserPostDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

@Mapper
public interface SystemUserPostMapper extends BaseMapperX<SystemUserPostDO> {

    default List<SystemUserPostDO> selectListByUserId(Long userId) {
        return selectList(SystemUserPostDO::getUserId, userId);
    }

    default void deleteByUserIdAndPostId(Long userId, Collection<Long> postIds) {
        delete(new LambdaQueryWrapperX<SystemUserPostDO>()
                .eq(SystemUserPostDO::getUserId, userId)
                .in(SystemUserPostDO::getPostId, postIds));
    }

    default void deleteByUserId(Long userId) {
        delete(Wrappers.lambdaUpdate(SystemUserPostDO.class).eq(SystemUserPostDO::getUserId, userId));
    }

    default List<SystemUserPostDO> selectListByPostIds(Collection<Long> postIds) {
        return selectList(SystemUserPostDO::getPostId, postIds);
    }
}
