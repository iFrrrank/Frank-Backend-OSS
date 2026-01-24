package com.frank.cloud.module.crm.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.crm.entity.FollowUpRecordDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface FollowUpRecordMapper extends BaseMapperX<FollowUpRecordDO> {

    default void deleteByBiz(Integer bizType, Long bizId) {
        delete(new LambdaQueryWrapperX<FollowUpRecordDO>().eq(FollowUpRecordDO::getBizType, bizType).eq(FollowUpRecordDO::getBizId, bizId));
    }
}
