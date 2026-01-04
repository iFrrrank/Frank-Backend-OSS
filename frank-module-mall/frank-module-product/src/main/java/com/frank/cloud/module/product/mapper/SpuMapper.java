package com.frank.cloud.module.product.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.module.product.entity.SpuDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface SpuMapper extends BaseMapperX<SpuDO> {

    @Select("SELECT * FROM product_spu WHERE id = #{id}")
    SpuDO selectByIdIncludeDeleted(@Param("id") Long id);
}
