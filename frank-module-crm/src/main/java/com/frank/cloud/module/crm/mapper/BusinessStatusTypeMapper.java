package com.frank.cloud.module.crm.mapper;

import com.frank.cloud.framework.common.pojo.PageParam;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.crm.entity.BusinessStatusTypeDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface BusinessStatusTypeMapper extends BaseMapperX<BusinessStatusTypeDO> {

    default BusinessStatusTypeDO selectByName(String name) {
        return selectOne(BusinessStatusTypeDO::getName, name);
    }

    default PageResult<BusinessStatusTypeDO> selectPage(PageParam reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<BusinessStatusTypeDO>().orderByDesc(BusinessStatusTypeDO::getId));
    }
}
