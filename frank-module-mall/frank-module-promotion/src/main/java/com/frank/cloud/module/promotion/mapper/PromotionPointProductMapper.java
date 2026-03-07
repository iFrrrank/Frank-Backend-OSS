package com.frank.cloud.module.promotion.mapper;

import cn.hutool.core.lang.Assert;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.module.promotion.entity.PromotionPointProductDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PromotionPointProductMapper extends BaseMapperX<PromotionPointProductDO> {

    default PromotionPointProductDO selectListByActivityIdAndSkuId(Long activityId, Long skuId) {
        return selectOne(PromotionPointProductDO::getActivityId, activityId, PromotionPointProductDO::getSkuId, skuId);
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
        return update(null, new LambdaUpdateWrapper<PromotionPointProductDO>()
                .eq(PromotionPointProductDO::getId, id)
                .ge(PromotionPointProductDO::getStock, count)
                .setSql("stock = stock - " + count));
    }

    /**
     * 更新活动库存（增加）
     *
     * @param id    活动 Id
     * @param count 需要增加的库存（增加库存）
     */
    default void updateStockIncr(Long id, int count) {
        Assert.isTrue(count > 0);
        update(null, new LambdaUpdateWrapper<PromotionPointProductDO>()
                .eq(PromotionPointProductDO::getId, id)
                .setSql("stock = stock + " + count));
    }
}
