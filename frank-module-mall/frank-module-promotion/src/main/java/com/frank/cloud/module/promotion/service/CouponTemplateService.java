package com.frank.cloud.module.promotion.service;

import com.frank.cloud.module.promotion.entity.CouponTemplateDO;

public interface CouponTemplateService {

    /**
     * 更新优惠劵模板数量
     *
     * @param id        优惠劵模板 Id
     * @param incrCount 更新数量
     */
    void updateCouponTemplateTakeCount(Long id, int incrCount);

    /**
     * 获取优惠劵模板
     *
     * @param id 优惠劵模板 Id
     * @return 优惠劵模板
     */
    CouponTemplateDO getCouponTemplate(Long id);
}
