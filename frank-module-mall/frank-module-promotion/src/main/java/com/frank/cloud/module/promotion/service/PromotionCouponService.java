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

    /**
     * 获取用户的优惠劵列表
     *
     * @param userId 用户 Id
     * @param status 优惠劵状态
     * @return 优惠劵列表
     */
    List<PromotionCouponDO> getCouponList(Long userId, Integer status);

    /**
     * 使用优惠劵
     *
     * @param id      优惠劵 Id
     * @param userId  用户 Id
     * @param orderId 订单编号
     */
    void useCoupon(Long id, Long userId, Long orderId);

    /**
     * 退还已使用的优惠券
     *
     * @param id 优惠券 Id
     */
    void returnUsedCoupon(Long id);

    /**
     * 【管理员】给指定用户批量发送优惠券
     *
     * @param giveCoupons key: 优惠劵模版 Id，value：对应的数量
     * @param userId      用户 Id
     * @return 优惠券 Ids
     */
    List<Long> takeCouponsByAdmin(Map<Long, Integer> giveCoupons, Long userId);


    /**
     * 【管理员】作废指定用户的指定优惠劵
     *
     * @param giveCouponIds 赠送的优惠券 Id
     * @param userId        用户 Id
     */
    void invalidateCouponsByAdmin(List<Long> giveCouponIds, Long userId);
}
