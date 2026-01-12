package com.frank.cloud.module.statistics.service.impl;

import com.frank.cloud.module.statistics.mapper.TradeOrderStatisticsMapper;
import com.frank.cloud.module.statistics.service.TradeOrderStatisticsService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class TradeOrderStatisticsServiceImpl implements TradeOrderStatisticsService {

    @Resource
    private TradeOrderStatisticsMapper tradeOrderStatisticsMapper;

    /**
     * 通过订单状态、物流类型，获取交易订单数量
     *
     * @param status       订单状态
     * @param deliveryType 物流类型
     * @return 交易订单数量
     */
    @Override
    public Long getCountByStatusAndDeliveryType(Integer status, Integer deliveryType) {
        return tradeOrderStatisticsMapper.selectCountByStatusAndDeliveryType(status, deliveryType);
    }
}
