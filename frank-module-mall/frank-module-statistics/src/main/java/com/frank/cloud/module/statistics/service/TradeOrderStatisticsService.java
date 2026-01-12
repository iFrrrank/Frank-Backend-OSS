package com.frank.cloud.module.statistics.service;

public interface TradeOrderStatisticsService {

    /**
     * 通过订单状态、物流类型，获取交易订单数量
     *
     * @param status       订单状态
     * @param deliveryType 物流类型
     * @return 交易订单数量
     */
    Long getCountByStatusAndDeliveryType(Integer status, Integer deliveryType);
}
