package com.frank.cloud.module.crm.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.module.crm.entity.BusinessProductDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface BusinessProductMapper extends BaseMapperX<BusinessProductDO> {

    default List<BusinessProductDO> selectListByBusinessId(Long businessId) {
        return selectList(BusinessProductDO::getBusinessId, businessId);
    }
}
