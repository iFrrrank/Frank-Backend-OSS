package com.frank.cloud.module.fms.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.fms.entity.FmsClosingPeriodDO;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;

/**
 * FMS 结账期间 Mapper
 */
@Mapper
public interface FmsClosingPeriodMapper extends BaseMapperX<FmsClosingPeriodDO> {

    default FmsClosingPeriodDO selectByPeriod(Long accountSetId,
                                              LocalDateTime beginTime, LocalDateTime endTime) {
        return selectOne(new LambdaQueryWrapperX<FmsClosingPeriodDO>()
                .eq(FmsClosingPeriodDO::getAccountSetId, accountSetId)
                .between(FmsClosingPeriodDO::getClosingTime, beginTime, endTime));
    }

    default FmsClosingPeriodDO selectLatestByAccountSetId(Long accountSetId) {
        return selectLastOne(new LambdaQueryWrapperX<FmsClosingPeriodDO>()
                .eq(FmsClosingPeriodDO::getAccountSetId, accountSetId)
                .orderByAsc(FmsClosingPeriodDO::getClosingTime)
                .orderByAsc(FmsClosingPeriodDO::getId));
    }
}
