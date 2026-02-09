package com.frank.cloud.module.promotion.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.enums.CouponTakeTypeEnum;
import com.frank.cloud.module.promotion.entity.PromotionCouponDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionCouponPageReqVO;

import javax.validation.Valid;
import java.util.List;
import java.util.Map;
import java.util.Set;

public interface PromotionCouponService {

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
    PageResult<PromotionCouponDO> getCouponPage(@Valid PromotionCouponPageReqVO pageVO);

    /**
     * 【管理员】给用户发送优惠券
     *
     * @param templateId 优惠券模板 Id
     * @param userIds    用户 Ids
     * @return key: userId, value: 优惠券 Ids
     */
    default Map<Long, List<Long>> takeCouponByAdmin(Long templateId, Set<Long> userIds) {
        return takeCoupon(templateId, userIds, CouponTakeTypeEnum.ADMIN);
    }

    /**
     * 领取优惠券
     *
     * @param templateId 优惠券模板 Id
     * @param userIds    用户 Ids
     * @param takeType   优惠券领取方式
     * @return key: userId, value: 优惠券 Ids
     */
    Map<Long, List<Long>> takeCoupon(Long templateId, Set<Long> userIds, CouponTakeTypeEnum takeType);
}
