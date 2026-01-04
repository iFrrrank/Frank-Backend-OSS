package com.frank.cloud.module.product.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.product.entity.SkuDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.Collection;
import java.util.List;

@Mapper
public interface SkuMapper extends BaseMapperX<SkuDO> {

    @Select("SELECT * FROM product_sku WHERE id = #{id}")
    SkuDO selectByIdIncludeDeleted(@Param("id") Long id);

    default List<SkuDO> selectListBySpuId(Long spuId) {
        return selectList(SkuDO::getSpuId, spuId);
    }

    default List<SkuDO> selectListBySpuId(Collection<Long> spuIds) {
        return selectList(SkuDO::getSpuId, spuIds);
    }

    default void deleteBySpuId(Long spuId) {
        delete(new LambdaQueryWrapperX<SkuDO>().eq(SkuDO::getSpuId, spuId));
    }
}
