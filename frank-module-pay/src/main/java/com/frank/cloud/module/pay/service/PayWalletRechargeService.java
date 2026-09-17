package com.frank.cloud.module.pay.service;

/**
 * 钱包充值 Service 接口
 */
public interface PayWalletRechargeService {

    /**
     * 更新钱包充值成功
     *
     * @param id         钱包充值记录 Id
     * @param payOrderId 支付订单编号
     */
    void updateWalletRechargerPaid(Long id, Long payOrderId);

    /**
     * 发起钱包充值退款
     *
     * @param id     钱包 Id
     * @param userIp 用户 IP 地址
     */
    void refundWalletRecharge(Long id, String userIp);

    /**
     * 更新钱包充值记录为已退款
     *
     * @param id          钱包充值记录 Id
     * @param refundId    钱包充值退款 Id（格式：{id}-refund）
     * @param payRefundId 退款单 Id
     */
    void updateWalletRechargeRefunded(Long id, String refundId, Long payRefundId);
}
