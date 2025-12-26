package com.frank.cloud.module.pay.service;

public interface PayOrderService {

    /**
     * 获取指定支付应用的订单数量
     *
     * @param appId 支付应用 Id
     * @return 订单数量
     */
    Long getOrderCountByAppId(Long appId);
}
