package com.frank.cloud.module.promotion.mapper;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.enums.CouponTemplateValidityTypeEnum;
import com.frank.cloud.module.promotion.entity.PromotionCouponTemplateDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionCouponTemplatePageReqVO;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;
import java.util.List;
import java.util.function.Consumer;

@Mapper
public interface PromotionCouponTemplateMapper extends BaseMapperX<PromotionCouponTemplateDO> {

    static Consumer<LambdaQueryWrapper<PromotionCouponTemplateDO>> buildCanTakeQueryConsumer(List<Integer> canTakeTypes) {
        Consumer<LambdaQueryWrapper<PromotionCouponTemplateDO>> canTakeConsumer = null;
        if (CollUtil.isNotEmpty(canTakeTypes)) {
            canTakeConsumer = w ->
                    // 1. 状态为可用的
                    w.eq(PromotionCouponTemplateDO::getStatus, CommonStatusEnum.ENABLE.getStatus())
                            // 2. 领取方式一致
                            .in(PromotionCouponTemplateDO::getTakeType, canTakeTypes)
                            // 3.1 未过期
                            .and(ww -> ww.gt(PromotionCouponTemplateDO::getValidEndTime, LocalDateTime.now())
                                    // 3.2 领取之后
                                    .or().eq(PromotionCouponTemplateDO::getValidityType, CouponTemplateValidityTypeEnum.TERM.getType()))
                            // 4. 剩余数量大于 0，或者无限领取
                            .apply(" (take_count < total_count OR total_count = -1)");
        }
        return canTakeConsumer;
    }

    default int updateTakeCount(Long id, Integer incrCount) {
        LambdaUpdateWrapper<PromotionCouponTemplateDO> updateWrapper = new LambdaUpdateWrapper<PromotionCouponTemplateDO>()
                .eq(PromotionCouponTemplateDO::getId, id)
                .setSql("take_count = take_count + " + incrCount);
        // 增加已领取的数量（incrCount 为正数），需要考虑发放数量 totalCount 的限制
        if (incrCount > 0) {
            updateWrapper.and(i -> i.apply("take_count < total_count")
                    .or().eq(PromotionCouponTemplateDO::getTotalCount, PromotionCouponTemplateDO.TOTAL_COUNT_MAX));
        }
        return update(updateWrapper);
    }

    default PageResult<PromotionCouponTemplateDO> selectPage(PromotionCouponTemplatePageReqVO reqVO) {
        // 构建可领取的查询条件
        Consumer<LambdaQueryWrapper<PromotionCouponTemplateDO>> canTakeConsumer = buildCanTakeQueryConsumer(reqVO.getCanTakeTypes());
        // 执行分页查询
        return selectPage(reqVO, new LambdaQueryWrapperX<PromotionCouponTemplateDO>()
                .likeIfPresent(PromotionCouponTemplateDO::getName, reqVO.getName())
                .eqIfPresent(PromotionCouponTemplateDO::getStatus, reqVO.getStatus())
                .eqIfPresent(PromotionCouponTemplateDO::getDiscountType, reqVO.getDiscountType())
                .betweenIfPresent(PromotionCouponTemplateDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(PromotionCouponTemplateDO::getProductScope, reqVO.getProductScope())
                .and(reqVO.getProductScopeValue() != null, w -> w.apply("FIND_IN_SET({0}, product_scope_values)",
                        reqVO.getProductScopeValue()))
                .and(canTakeConsumer != null, canTakeConsumer)
                .orderByDesc(PromotionCouponTemplateDO::getId));
    }
}
