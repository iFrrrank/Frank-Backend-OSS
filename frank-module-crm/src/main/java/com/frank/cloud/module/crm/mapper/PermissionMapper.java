package com.frank.cloud.module.crm.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.crm.entity.PermissionDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

@Mapper
public interface PermissionMapper extends BaseMapperX<PermissionDO> {

    default Long selectListByBiz(Collection<Integer> bizTypes, Collection<Long> bizIds, Collection<Long> userIds) {
        return selectCount(new LambdaQueryWrapperX<PermissionDO>().in(PermissionDO::getBizType, bizTypes)
                .in(PermissionDO::getBizId, bizIds).in(PermissionDO::getUserId, userIds));
    }

    default int deletePermission(Integer bizType, Long bizId) {
        return delete(new LambdaQueryWrapperX<PermissionDO>().eq(PermissionDO::getBizType, bizType).eq(PermissionDO::getBizId, bizId));
    }

    default PermissionDO selectByBizTypeAndBizIdByUserId(Integer bizType, Long bizId, Long userId) {
        return selectOne(new LambdaQueryWrapperX<PermissionDO>().eq(PermissionDO::getBizType, bizType)
                .eq(PermissionDO::getBizId, bizId).eq(PermissionDO::getUserId, userId));
    }

    default List<PermissionDO> selectByBizTypeAndBizId(Integer bizType, Long bizId) {
        return selectList(new LambdaQueryWrapperX<PermissionDO>().eq(PermissionDO::getBizType, bizType).eq(PermissionDO::getBizId, bizId));
    }

    default List<PermissionDO> selectByBizTypeAndBizIds(Integer bizType, Collection<Long> bizIds) {
        return selectList(new LambdaQueryWrapperX<PermissionDO>().eq(PermissionDO::getBizType, bizType).in(PermissionDO::getBizId, bizIds));
    }

    default List<PermissionDO> selectListByBizTypeAndBizIdAndLevel(Integer bizType, Long bizId, Integer level) {
        return selectList(new LambdaQueryWrapperX<PermissionDO>().eq(PermissionDO::getBizType, bizType)
                .eq(PermissionDO::getBizId, bizId).eq(PermissionDO::getLevel, level));
    }

    default PermissionDO selectByBizAndUserId(Integer bizType, Long bizId, Long userId) {
        return selectOne(new LambdaQueryWrapperX<PermissionDO>().eq(PermissionDO::getBizType, bizType).eq(PermissionDO::getBizId, bizId).eq(PermissionDO::getUserId, userId));
    }

    default PermissionDO selectByIdAndUserId(Long id, Long userId) {
        return selectOne(PermissionDO::getId, id, PermissionDO::getUserId, userId);
    }
}
