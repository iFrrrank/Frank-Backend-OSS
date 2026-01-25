package com.frank.cloud.module.crm.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.QueryWrapperX;
import com.frank.cloud.module.crm.entity.ContractConfigDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ContractConfigMapper extends BaseMapperX<ContractConfigDO> {

    default ContractConfigDO selectOne() {
        return selectOne(new QueryWrapperX<ContractConfigDO>().limitN(1));
    }
}
