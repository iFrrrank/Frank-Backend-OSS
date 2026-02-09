package com.frank.cloud.module.promotion.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.module.promotion.entity.PromotionSeckillProductDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

@Mapper
public interface PromotionSeckillProductMapper extends BaseMapperX<PromotionSeckillProductDO> {

    default List<PromotionSeckillProductDO> selectListByActivityId(Long activityId) {
        return selectList(PromotionSeckillProductDO::getActivityId, activityId);
    }

    default List<PromotionSeckillProductDO> selectListByActivityId(Collection<Long> ids) {
        return selectList(PromotionSeckillProductDO::getActivityId, ids);
    }
}
