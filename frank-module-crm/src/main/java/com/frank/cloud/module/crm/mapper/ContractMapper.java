package com.frank.cloud.module.crm.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.module.crm.entity.ContractDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ContractMapper extends BaseMapperX<ContractDO> {

    default Long selectCountByBusinessId(Long businessId) {
        return selectCount(ContractDO::getBusinessId, businessId);
    }

    default Long selectCountByContactId(Long contactId) {
        return selectCount(ContractDO::getSignContactId, contactId);
    }

    default ContractDO selectByNo(String no) {
        return selectOne(ContractDO::getNo, no);
    }
}
