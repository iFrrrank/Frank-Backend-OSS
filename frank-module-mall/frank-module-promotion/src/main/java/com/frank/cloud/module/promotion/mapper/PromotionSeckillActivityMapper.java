package com.frank.cloud.module.promotion.mapper;

import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.promotion.entity.PromotionSeckillActivityDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionSeckillActivityPageReqVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface PromotionSeckillActivityMapper extends BaseMapperX<PromotionSeckillActivityDO> {

    default List<PromotionSeckillActivityDO> selectListBySpuIdAndStatus(Long spuId, Integer status) {
        return selectList(PromotionSeckillActivityDO::getSpuId, spuId, PromotionSeckillActivityDO::getStatus, status);
    }

    default PageResult<PromotionSeckillActivityDO> selectPage(PromotionSeckillActivityPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PromotionSeckillActivityDO>()
                .likeIfPresent(PromotionSeckillActivityDO::getName, reqVO.getName())
                .eqIfPresent(PromotionSeckillActivityDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(PromotionSeckillActivityDO::getCreateTime, reqVO.getCreateTime())
                .apply(ObjectUtil.isNotNull(reqVO.getConfigId()), "FIND_IN_SET(" + reqVO.getConfigId() + ", config_ids) > 0")
                .orderByDesc(PromotionSeckillActivityDO::getId));
    }

    /**
     * 更新活动库存（减少）
     *
     * @param id    活动 Id
     * @param count 扣减的库存数量（正数）
     * @return 影响的行数
     */
    default int updateStockDecr(Long id, int count) {
        Assert.isTrue(count > 0);
        return update(null, new LambdaUpdateWrapper<PromotionSeckillActivityDO>()
                .eq(PromotionSeckillActivityDO::getId, id)
                .ge(PromotionSeckillActivityDO::getStock, count)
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
        update(null, new LambdaUpdateWrapper<PromotionSeckillActivityDO>()
                .eq(PromotionSeckillActivityDO::getId, id)
                .setSql("stock = stock + " + count));
    }
}
