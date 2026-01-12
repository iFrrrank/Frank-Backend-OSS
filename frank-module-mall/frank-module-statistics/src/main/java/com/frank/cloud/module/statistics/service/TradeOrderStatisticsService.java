package com.frank.cloud.module.statistics.service;

import com.frank.cloud.module.statistics.entity.vo.DataComparisonRespVO;
import com.frank.cloud.module.statistics.entity.vo.TradeOrderSummaryRespVO;

public interface TradeOrderStatisticsService {

    /**
     * 通过订单状态、物流类型，获取交易订单数量
     *
     * @param status       订单状态
     * @param deliveryType 物流类型
     * @return 交易订单数量
     */
    Long getCountByStatusAndDeliveryType(Integer status, Integer deliveryType);

    /**
     * 获取交易订单销售额对比
     *
     * @return 交易订单销售额对比
     */
    DataComparisonRespVO<TradeOrderSummaryRespVO> getOrderComparison();
}
