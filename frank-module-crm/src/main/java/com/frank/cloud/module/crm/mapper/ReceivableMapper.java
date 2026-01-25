package com.frank.cloud.module.crm.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.module.crm.entity.ReceivableDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ReceivableMapper extends BaseMapperX<ReceivableDO> {

    default Long selectCountByContractId(Long contractId) {
        return selectCount(ReceivableDO::getContractId, contractId);
    }
}
