package com.frank.cloud.module.promotion.mapper;

import cn.hutool.core.lang.Assert;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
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

    default PromotionSeckillProductDO selectByActivityIdAndSkuId(Long activityId, Long skuId) {
        return selectOne(PromotionSeckillProductDO::getActivityId, activityId, PromotionSeckillProductDO::getSkuId, skuId);
    }

    /**
     * 更新活动库存（减少）
     *
     * @param id    活动 Id
     * @param count 扣减的库存数量（减少库存）
     * @return 影响的行数
     */
    default int updateStockDecr(Long id, int count) {
        Assert.isTrue(count > 0);
        return update(null, new LambdaUpdateWrapper<PromotionSeckillProductDO>()
                .eq(PromotionSeckillProductDO::getId, id)
                .ge(PromotionSeckillProductDO::getStock, count)
                .setSql("stock = stock - " + count));
    }

    /**
     * 更新活动库存（增加）
     *
     * @param id    活动 Id
     * @param count 增加的库存数量（增加库存）
     */
    default void updateStockIncr(Long id, int count) {
        Assert.isTrue(count > 0);
        update(null, new LambdaUpdateWrapper<PromotionSeckillProductDO>()
                .eq(PromotionSeckillProductDO::getId, id)
                .setSql("stock = stock + " + count));
    }
}
