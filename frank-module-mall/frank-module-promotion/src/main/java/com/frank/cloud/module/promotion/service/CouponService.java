package com.frank.cloud.module.promotion.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.CouponDO;
import com.frank.cloud.module.promotion.entity.vo.CouponPageReqVO;

import javax.validation.Valid;

public interface CouponService {

    /**
     * 删除优惠劵
     *
     * @param id 优惠劵 Id
     */
    void deleteCoupon(Long id);

    /**
     * 获取优惠劵分页列表
     *
     * @param pageVO 优惠劵分页请求
     * @return 优惠劵分页列表
     */
    PageResult<CouponDO> getCouponPage(@Valid CouponPageReqVO pageVO);
}
