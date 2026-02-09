package com.frank.cloud.module.promotion.mapper;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.module.promotion.entity.PromotionDiscountProductDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

@Mapper
public interface PromotionDiscountProductMapper extends BaseMapperX<PromotionDiscountProductDO> {

    default List<PromotionDiscountProductDO> selectListByActivityId(Long activityId) {
        return selectList(PromotionDiscountProductDO::getActivityId, activityId);
    }

    default List<PromotionDiscountProductDO> selectListByActivityId(Collection<Long> activityIds) {
        return selectList(PromotionDiscountProductDO::getActivityId, activityIds);
    }

    default void updateByActivityId(PromotionDiscountProductDO discountProductDO) {
        update(discountProductDO, new LambdaUpdateWrapper<PromotionDiscountProductDO>().eq(PromotionDiscountProductDO::getActivityId, discountProductDO.getActivityId()));
    }

    default void deleteByActivityId(Long activityId) {
        delete(PromotionDiscountProductDO::getActivityId, activityId);
    }
}
