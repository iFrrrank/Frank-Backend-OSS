package com.frank.cloud.module.trade.service;

import com.frank.cloud.module.trade.entity.TradeOrderDO;
import com.frank.cloud.module.trade.entity.vo.TradeOrderDeliveryReqVO;
import com.frank.cloud.module.trade.entity.vo.TradeOrderRemarkReqVO;
import com.frank.cloud.module.trade.entity.vo.TradeOrderUpdateAddressReqVO;
import com.frank.cloud.module.trade.entity.vo.TradeOrderUpdatePriceReqVO;

import javax.validation.constraints.NotNull;
import java.util.List;

public interface TradeOrderUpdateService {

    /**
     * 当售后取消（用户取消、管理员驳回、管理员拒绝收货）后，更新交易订单项的售后状态
     *
     * @param id 交易订单项 Id
     */
    void updateOrderItemWhenAfterSaleCancel(@NotNull Long id);

    /**
     * 取消支付订单的退款回调
     *
     * @param id          订单编号
     * @param payRefundId 支付退款编号
     */
    void updatePaidOrderRefunded(Long id, Long payRefundId);

    /**
     * 当售后完成后，更新交易订单项的售后状态
     *
     * @param id          交易订单项 Id
     * @param refundPrice 退款金额
     */
    void updateOrderItemWhenAfterSaleSuccess(@NotNull Long id, @NotNull Integer refundPrice);

    /**
     * 【系统】自动取消订单
     *
     * @return 取消的订单数量
     */
    int cancelOrderBySystem();

    /**
     * 【系统】创建订单项的评论
     *
     * @return 被评论的订单数
     */
    int createOrderItemCommentBySystem();

    /**
     * 【系统】自动收货交易订单
     *
     * @return 收货的数量
     */
    int receiveOrderBySystem();

    /**
     * 更新拼团相关信息到订单
     *
     * @param orderId             订单编号
     * @param activityId          拼团活动 Id
     * @param combinationRecordId 拼团记录 Id
     * @param headId              团长 Id
     */
    void updateOrderCombinationInfo(Long orderId, Long activityId, Long combinationRecordId, Long headId);

    /**
     * 更新下单赠送的优惠券 Ids 到订单
     *
     * @param userId        用户 Id
     * @param orderId       订单编号
     * @param giveCouponIds 赠送的优惠券 Ids
     */
    void updateOrderGiveCouponIds(Long userId, Long orderId, List<Long> giveCouponIds);

    /**
     * 订单发货
     *
     * @param deliveryReqVO 订单发货请求
     */
    void deliveryOrder(TradeOrderDeliveryReqVO deliveryReqVO);

    /**
     * 交易订单备注
     *
     * @param reqVO 交易订单备注请求
     */
    void updateOrderRemark(TradeOrderRemarkReqVO reqVO);

    /**
     * 订单调价
     *
     * @param reqVO 订单调价请求
     */
    void updateOrderPrice(TradeOrderUpdatePriceReqVO reqVO);

    /**
     * 修改订单收货地址
     *
     * @param reqVO 修改订单收货地址请求
     */
    void updateOrderAddress(TradeOrderUpdateAddressReqVO reqVO);

    /**
     * 核销订单
     *
     * @param id     交易订单编号
     * @param userId 用户 Id
     */
    void pickUpOrderByAdmin(Long userId, Long id);

    /**
     * 核销订单
     *
     * @param userId           用户 Id
     * @param pickUpVerifyCode 自提核销码
     */
    void pickUpOrderByAdmin(Long userId, String pickUpVerifyCode);

    /**
     * 查询核销码对应的订单
     *
     * @param pickUpVerifyCode 自提核销码
     * @return 交易订单详情
     */
    TradeOrderDO getByPickUpVerifyCode(String pickUpVerifyCode);
}
