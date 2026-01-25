package com.frank.cloud.module.crm.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.crm.entity.ContractProductDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ContractProductMapper extends BaseMapperX<ContractProductDO> {

    default List<ContractProductDO> selectListByContractId(Long contractId) {
        return selectList(new LambdaQueryWrapperX<ContractProductDO>().eq(ContractProductDO::getContractId, contractId));
    }
}
