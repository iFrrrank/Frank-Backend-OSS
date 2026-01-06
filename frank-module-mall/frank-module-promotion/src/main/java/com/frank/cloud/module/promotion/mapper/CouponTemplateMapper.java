package com.frank.cloud.module.promotion.mapper;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.module.promotion.entity.CouponTemplateDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface CouponTemplateMapper extends BaseMapperX<CouponTemplateDO> {

    default int updateTakeCount(Long id, Integer incrCount) {
        LambdaUpdateWrapper<CouponTemplateDO> updateWrapper = new LambdaUpdateWrapper<CouponTemplateDO>()
                .eq(CouponTemplateDO::getId, id)
                .setSql("take_count = take_count + " + incrCount);
        // 增加已领取的数量（incrCount 为正数），需要考虑发放数量 totalCount 的限制
        if (incrCount > 0) {
            updateWrapper.and(i -> i.apply("take_count < total_count")
                    .or().eq(CouponTemplateDO::getTotalCount, CouponTemplateDO.TOTAL_COUNT_MAX));
        }
        return update(updateWrapper);
    }
}
