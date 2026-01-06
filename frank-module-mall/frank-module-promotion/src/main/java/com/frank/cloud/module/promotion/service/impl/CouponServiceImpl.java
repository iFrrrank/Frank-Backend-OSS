package com.frank.cloud.module.promotion.service.impl;

import com.frank.cloud.module.enums.CouponStatusEnum;
import com.frank.cloud.module.promotion.entity.CouponDO;
import com.frank.cloud.module.promotion.mapper.CouponMapper;
import com.frank.cloud.module.promotion.service.CouponService;
import com.frank.cloud.module.promotion.service.CouponTemplateService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.COUPON_DELETE_FAIL_USED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.COUPON_NOT_EXISTS;
import static java.util.Arrays.asList;

@Service
public class CouponServiceImpl implements CouponService {

    @Resource
    private CouponTemplateService couponTemplateService;

    @Resource
    private CouponMapper couponMapper;

    /**
     * 删除优惠劵
     *
     * @param id 优惠劵 Id
     */
    @Override
    @Transactional
    public void deleteCoupon(Long id) {
        // 校验存在
        CouponDO coupon = validateCouponExists(id);

        // 更新优惠劵
        int deleteCount = couponMapper.delete(id, asList(CouponStatusEnum.UNUSED.getStatus(), CouponStatusEnum.EXPIRE.getStatus()));
        if (deleteCount == 0) {
            throw exception(COUPON_DELETE_FAIL_USED);
        }

        // 减少优惠劵模板的领取数量 -1
        couponTemplateService.updateCouponTemplateTakeCount(coupon.getTemplateId(), -1);
    }

    /**
     * 校验优惠券是否存在
     *
     * @param id 优惠券 Id
     * @return 优惠券
     */
    private CouponDO validateCouponExists(Long id) {
        CouponDO coupon = couponMapper.selectById(id);
        if (coupon == null) {
            throw exception(COUPON_NOT_EXISTS);
        }
        return coupon;
    }
}
