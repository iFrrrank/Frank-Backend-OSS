package com.frank.cloud.module.pay.service;

import com.frank.cloud.module.pay.framework.pay.core.client.dto.order.PayOrderRespDTO;

public interface PayOrderService {

    /**
     * 获取指定支付应用的订单数量
     *
     * @param appId 支付应用 Id
     * @return 订单数量
     */
    Long getOrderCountByAppId(Long appId);

    /**
     * 通知支付单成功
     *
     * @param channelId 支付渠道 Id
     * @param notify    通知
     */
    void notifyOrder(Long channelId, PayOrderRespDTO notify);
}
