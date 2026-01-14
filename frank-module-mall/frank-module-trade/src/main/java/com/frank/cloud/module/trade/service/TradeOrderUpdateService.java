package com.frank.cloud.module.trade.service;

import javax.validation.constraints.NotNull;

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
}
