package com.frank.cloud.module.promotion.service.impl;

import com.frank.cloud.module.promotion.entity.CouponTemplateDO;
import com.frank.cloud.module.promotion.mapper.CouponTemplateMapper;
import com.frank.cloud.module.promotion.service.CouponTemplateService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.COUPON_TEMPLATE_NOT_ENOUGH;

@Service
public class CouponTemplateServiceImpl implements CouponTemplateService {

    @Resource
    private CouponTemplateMapper couponTemplateMapper;

    /**
     * 更新优惠劵模板数量
     *
     * @param id        优惠劵模板 Id
     * @param incrCount 更新数量
     */
    @Override
    public void updateCouponTemplateTakeCount(Long id, int incrCount) {
        int updateCount = couponTemplateMapper.updateTakeCount(id, incrCount);
        if (updateCount == 0) {
            throw exception(COUPON_TEMPLATE_NOT_ENOUGH);
        }
    }

    /**
     * 获取优惠劵模板
     *
     * @param id 优惠劵模板 Id
     * @return 优惠劵模板
     */
    @Override
    public CouponTemplateDO getCouponTemplate(Long id) {
        return couponTemplateMapper.selectById(id);
    }
}
