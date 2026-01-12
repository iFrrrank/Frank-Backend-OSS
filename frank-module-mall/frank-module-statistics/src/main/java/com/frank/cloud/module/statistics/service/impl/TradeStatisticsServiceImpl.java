package com.frank.cloud.module.statistics.service.impl;

import cn.hutool.core.date.LocalDateTimeUtil;
import com.frank.cloud.framework.common.util.date.LocalDateTimeUtils;
import com.frank.cloud.module.statistics.entity.bo.TradeSummaryRespBO;
import com.frank.cloud.module.statistics.mapper.TradeStatisticsMapper;
import com.frank.cloud.module.statistics.service.TradeStatisticsService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;

@Service
public class TradeStatisticsServiceImpl implements TradeStatisticsService {

    @Resource
    private TradeStatisticsMapper tradeStatisticsMapper;

    /**
     * 统计指定日期的交易数据
     *
     * @param days 统计的日期范围
     * @return 交易数据
     */
    @Override
    public TradeSummaryRespBO getTradeSummaryByDays(int days) {
        LocalDateTime date = LocalDateTime.now().plusDays(days);
        return tradeStatisticsMapper.selectOrderCreateCountSumAndOrderPayPriceSumByTimeBetween(LocalDateTimeUtil.beginOfDay(date), LocalDateTimeUtil.endOfDay(date));
    }

    /**
     * 统计指定月份的交易数据
     *
     * @param months 统计的月份范围
     * @return 交易数据
     */
    @Override
    public TradeSummaryRespBO getTradeSummaryByMonths(int months) {
        LocalDateTime monthDate = LocalDateTime.now().plusMonths(months);
        return tradeStatisticsMapper.selectOrderCreateCountSumAndOrderPayPriceSumByTimeBetween(LocalDateTimeUtils.beginOfMonth(monthDate), LocalDateTimeUtils.endOfMonth(monthDate));
    }
}
