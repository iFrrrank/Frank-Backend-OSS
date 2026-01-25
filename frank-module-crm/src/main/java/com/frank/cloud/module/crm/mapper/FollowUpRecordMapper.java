package com.frank.cloud.module.crm.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.crm.entity.FollowUpRecordDO;
import com.frank.cloud.module.crm.entity.vo.FollowUpRecordPageReqVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

@Mapper
public interface FollowUpRecordMapper extends BaseMapperX<FollowUpRecordDO> {

    default void deleteByBiz(Integer bizType, Long bizId) {
        delete(new LambdaQueryWrapperX<FollowUpRecordDO>().eq(FollowUpRecordDO::getBizType, bizType).eq(FollowUpRecordDO::getBizId, bizId));
    }

    default List<FollowUpRecordDO> selectListByBiz(Integer bizType, Collection<Long> bizIds) {
        return selectList(new LambdaQueryWrapperX<FollowUpRecordDO>().eq(FollowUpRecordDO::getBizType, bizType).in(FollowUpRecordDO::getBizId, bizIds));
    }

    default PageResult<FollowUpRecordDO> selectPage(FollowUpRecordPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<FollowUpRecordDO>()
                .eqIfPresent(FollowUpRecordDO::getBizType, reqVO.getBizType())
                .eqIfPresent(FollowUpRecordDO::getBizId, reqVO.getBizId())
                .orderByDesc(FollowUpRecordDO::getId));
    }
}
