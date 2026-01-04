package com.frank.cloud.module.product.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.module.product.entity.SkuDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface SkuMapper extends BaseMapperX<SkuDO> {

    @Select("SELECT * FROM product_sku WHERE id = #{id}")
    SkuDO selectByIdIncludeDeleted(@Param("id") Long id);
}
