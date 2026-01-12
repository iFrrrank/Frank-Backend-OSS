package com.frank.cloud.module.statistics.service;

import com.frank.cloud.module.statistics.entity.TradeStatisticsDO;
import com.frank.cloud.module.statistics.entity.bo.TradeSummaryRespBO;
import com.frank.cloud.module.statistics.entity.vo.DataComparisonRespVO;
import com.frank.cloud.module.statistics.entity.vo.TradeTrendSummaryRespVO;

import java.time.LocalDateTime;
import java.util.List;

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

    /**
     * 获取交易状况统计
     *
     * @param beginTime 统计的开始时间
     * @param endTime   统计的结束时间
     * @return 交易状况统计
     */
    DataComparisonRespVO<TradeTrendSummaryRespVO> getTradeStatisticsAnalyse(LocalDateTime beginTime, LocalDateTime endTime);

    /**
     * 获取交易状况明细
     *
     * @param beginTime 统计的开始时间
     * @param endTime   统计的结束时间
     * @return 交易状况明细
     */
    List<TradeStatisticsDO> getTradeStatisticsList(LocalDateTime beginTime, LocalDateTime endTime);
}
