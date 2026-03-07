package com.frank.cloud.module.promotion.mapper;

import cn.hutool.core.lang.Assert;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.module.promotion.entity.PromotionPointActivityDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PromotionPointActivityMapper extends BaseMapperX<PromotionPointActivityDO> {

    /**
     * 更新活动库存（减少）
     *
     * @param id    活动 Id
     * @param count 扣减的库存数量（正数）
     * @return 影响的行数
     */
    default int updateStockDecr(Long id, int count) {
        Assert.isTrue(count > 0);
        return update(null, new LambdaUpdateWrapper<PromotionPointActivityDO>()
                .eq(PromotionPointActivityDO::getId, id)
                .ge(PromotionPointActivityDO::getStock, count)
                .setSql("stock = stock - " + count));
    }

    /**
     * 更新活动库存（增加）
     *
     * @param id    活动 Id
     * @param count 增加的库存数量（正数）
     */
    default void updateStockIncr(Long id, int count) {
        Assert.isTrue(count > 0);
        update(null, new LambdaUpdateWrapper<PromotionPointActivityDO>()
                .eq(PromotionPointActivityDO::getId, id)
                .setSql("stock = stock + " + count));
    }
}
