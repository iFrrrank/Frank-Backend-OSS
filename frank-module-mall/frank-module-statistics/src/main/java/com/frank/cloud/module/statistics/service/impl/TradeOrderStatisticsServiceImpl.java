package com.frank.cloud.module.statistics.service.impl;

import cn.hutool.core.date.LocalDateTimeUtil;
import com.frank.cloud.module.statistics.entity.vo.DataComparisonRespVO;
import com.frank.cloud.module.statistics.entity.vo.TradeOrderSummaryRespVO;
import com.frank.cloud.module.statistics.mapper.TradeOrderStatisticsMapper;
import com.frank.cloud.module.statistics.service.TradeOrderStatisticsService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;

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

    /**
     * 获取交易订单销售额对比
     *
     * @return 交易订单销售额对比
     */
    @Override
    public DataComparisonRespVO<TradeOrderSummaryRespVO> getOrderComparison() {
        return new DataComparisonRespVO<TradeOrderSummaryRespVO>().setValue(getPayPriceSummary(LocalDateTime.now()))
                .setReference(getPayPriceSummary(LocalDateTime.now().minusDays(1)));
    }

    /**
     * 统计指定日期的交易订单
     *
     * @param date 统计的日期
     * @return 交易订单
     */
    private TradeOrderSummaryRespVO getPayPriceSummary(LocalDateTime date) {
        LocalDateTime beginTime = LocalDateTimeUtil.beginOfDay(date);
        LocalDateTime endTime = LocalDateTimeUtil.endOfDay(date);
        return tradeOrderStatisticsMapper.selectPaySummaryByPayStatusAndPayTimeBetween(Boolean.TRUE, beginTime, endTime);
    }
}
