package com.frank.cloud.module.crm.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.crm.entity.CustomerPoolConfigDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface CustomerPoolConfigMapper extends BaseMapperX<CustomerPoolConfigDO> {

    default CustomerPoolConfigDO selectOne() {
        return selectOne(new LambdaQueryWrapperX<CustomerPoolConfigDO>().last("LIMIT 1"));
    }
}
