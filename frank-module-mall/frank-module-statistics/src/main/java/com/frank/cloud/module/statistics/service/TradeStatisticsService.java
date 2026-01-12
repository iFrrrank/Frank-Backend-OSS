package com.frank.cloud.module.statistics.service;

import com.frank.cloud.module.statistics.entity.bo.TradeSummaryRespBO;

public interface TradeStatisticsService {

    /**
     * 统计指定日期的交易数据
     *
     * @param days 统计的日期范围
     * @return 交易数据
     */
    TradeSummaryRespBO getTradeSummaryByDays(int days);

    /**
     * 统计指定月份的交易数据
     *
     * @param months 统计的月份范围
     * @return 交易数据
     */
    TradeSummaryRespBO getTradeSummaryByMonths(int months);
}
