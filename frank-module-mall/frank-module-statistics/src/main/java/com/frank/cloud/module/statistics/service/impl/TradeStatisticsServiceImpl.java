package com.frank.cloud.module.statistics.service.impl;

import cn.hutool.core.date.LocalDateTimeUtil;
import com.frank.cloud.framework.common.util.date.LocalDateTimeUtils;
import com.frank.cloud.module.statistics.entity.bo.TradeSummaryRespBO;
import com.frank.cloud.module.statistics.entity.convert.TradeStatisticsConvert;
import com.frank.cloud.module.statistics.entity.vo.DataComparisonRespVO;
import com.frank.cloud.module.statistics.entity.vo.TradeTrendSummaryRespVO;
import com.frank.cloud.module.statistics.mapper.TradeStatisticsMapper;
import com.frank.cloud.module.statistics.service.TradeStatisticsService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.Duration;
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

    /**
     * 获取交易状况统计
     *
     * @param beginTime 统计的开始时间
     * @param endTime   统计的结束时间
     * @return 交易状况统计
     */
    @Override
    public DataComparisonRespVO<TradeTrendSummaryRespVO> getTradeStatisticsAnalyse(LocalDateTime beginTime, LocalDateTime endTime) {
        // 统计数据
        TradeTrendSummaryRespVO value = tradeStatisticsMapper.selectVoByTimeBetween(beginTime, endTime);
        // 对照数据
        LocalDateTime referenceBeginTime = beginTime.minus(Duration.between(beginTime, endTime));
        TradeTrendSummaryRespVO reference = tradeStatisticsMapper.selectVoByTimeBetween(referenceBeginTime, beginTime);
        return TradeStatisticsConvert.INSTANCE.convert(value, reference);
    }
}
