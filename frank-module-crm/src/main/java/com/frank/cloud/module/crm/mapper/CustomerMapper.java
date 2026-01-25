package com.frank.cloud.module.crm.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.crm.entity.CustomerDO;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.lang.Nullable;

@Mapper
public interface CustomerMapper extends BaseMapperX<CustomerDO> {

    default Long selectCountByDealStatusAndOwnerUserId(@Nullable Boolean dealStatus, Long ownerUserId) {
        return selectCount(new LambdaQueryWrapperX<CustomerDO>().eqIfPresent(CustomerDO::getDealStatus, dealStatus).eq(CustomerDO::getOwnerUserId, ownerUserId));
    }
}
