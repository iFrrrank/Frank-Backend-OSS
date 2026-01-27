package com.frank.cloud.module.crm.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.MPJLambdaWrapperX;
import com.frank.cloud.module.crm.entity.ReceivablePlanDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ReceivablePlanMapper extends BaseMapperX<ReceivablePlanDO> {

    default ReceivablePlanDO selectMaxPeriodByContractId(Long contractId) {
        return selectOne(new MPJLambdaWrapperX<ReceivablePlanDO>()
                .eq(ReceivablePlanDO::getContractId, contractId)
                .orderByDesc(ReceivablePlanDO::getPeriod)
                .last("LIMIT 1"));
    }
}
