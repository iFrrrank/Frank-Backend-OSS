package com.frank.cloud.module.promotion.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.module.promotion.entity.PromotionCombinationProductDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

@Mapper
public interface PromotionCombinationProductMapper extends BaseMapperX<PromotionCombinationProductDO> {

    default List<PromotionCombinationProductDO> selectListByActivityIds(Collection<Long> ids) {
        return selectList(PromotionCombinationProductDO::getActivityId, ids);
    }
}
