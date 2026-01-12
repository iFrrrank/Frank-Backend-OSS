package com.frank.cloud.module.statistics.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import com.frank.cloud.module.enums.TimeRangeTypeEnum;
import com.frank.cloud.module.statistics.entity.vo.DataComparisonRespVO;
import com.frank.cloud.module.statistics.entity.vo.TradeOrderSummaryRespVO;
import com.frank.cloud.module.statistics.entity.vo.TradeOrderTrendReqVO;
import com.frank.cloud.module.statistics.entity.vo.TradeOrderTrendRespVO;
import com.frank.cloud.module.statistics.mapper.TradeOrderStatisticsMapper;
import com.frank.cloud.module.statistics.service.TradeOrderStatisticsService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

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
     * 获取订单量趋势统计
     *
     * @param reqVO 获取订单量趋势统计请求
     * @return 订单量趋势统计
     */
    @Override
    public List<DataComparisonRespVO<TradeOrderTrendRespVO>> getOrderCountTrendComparison(TradeOrderTrendReqVO reqVO) {
        // 查询当前数据
        List<TradeOrderTrendRespVO> value = getOrderCountTrend(reqVO.getType(), reqVO.getBeginTime(), reqVO.getEndTime());
        // 查询对照数据
        LocalDateTime referenceEndTime = reqVO.getBeginTime().minusDays(1);
        LocalDateTime referenceBeginTime = referenceEndTime.minus(Duration.between(reqVO.getBeginTime(), reqVO.getEndTime()));
        List<TradeOrderTrendRespVO> reference = getOrderCountTrend(reqVO.getType(), referenceBeginTime, referenceEndTime);
        // 顺序对比返回
        return IntStream.range(0, value.size())
                .mapToObj(index -> new DataComparisonRespVO<TradeOrderTrendRespVO>().setValue(CollUtil.get(value, index)).setReference(CollUtil.get(reference, index)))
                .collect(Collectors.toList());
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

    /**
     * 获取订单数量趋势统计
     *
     * @param timeRangeType 时间范围类型
     * @param beginTime     统计的开始时间
     * @param endTime       统计的结束时间
     * @return 订单数量趋势统计
     */
    private List<TradeOrderTrendRespVO> getOrderCountTrend(Integer timeRangeType, LocalDateTime beginTime, LocalDateTime endTime) {
        // 情况一：按年统计时，以月份分组
        if (TimeRangeTypeEnum.YEAR.getType().equals(timeRangeType)) {
            return tradeOrderStatisticsMapper.selectListByPayTimeBetweenAndGroupByMonth(beginTime, endTime);
        }
        // 情况二：其它以天分组（天、周、月）
        return tradeOrderStatisticsMapper.selectListByPayTimeBetweenAndGroupByDay(beginTime, endTime);
    }
}
