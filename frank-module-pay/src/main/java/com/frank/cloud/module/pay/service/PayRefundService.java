package com.frank.cloud.module.pay.service;

public interface PayRefundService {

    /**
     * 获取指定支付应用的退款数量
     *
     * @param appId 支付应用 Id
     * @return 退款数量
     */
    Long getRefundCountByAppId(Long appId);
}
