package com.frank.cloud.module.statistics.controller;

import cn.hutool.core.util.ArrayUtil;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.excel.core.util.ExcelUtils;
import com.frank.cloud.module.enums.AfterSaleStatusEnum;
import com.frank.cloud.module.enums.BrokerageWithdrawStatusEnum;
import com.frank.cloud.module.enums.DeliveryTypeEnum;
import com.frank.cloud.module.enums.TradeOrderStatusEnum;
import com.frank.cloud.module.statistics.entity.TradeStatisticsDO;
import com.frank.cloud.module.statistics.entity.bo.TradeSummaryRespBO;
import com.frank.cloud.module.statistics.entity.convert.TradeStatisticsConvert;
import com.frank.cloud.module.statistics.entity.vo.DataComparisonRespVO;
import com.frank.cloud.module.statistics.entity.vo.TradeOrderCountRespVO;
import com.frank.cloud.module.statistics.entity.vo.TradeOrderSummaryRespVO;
import com.frank.cloud.module.statistics.entity.vo.TradeOrderTrendReqVO;
import com.frank.cloud.module.statistics.entity.vo.TradeOrderTrendRespVO;
import com.frank.cloud.module.statistics.entity.vo.TradeSummaryRespVO;
import com.frank.cloud.module.statistics.entity.vo.TradeTrendReqVO;
import com.frank.cloud.module.statistics.entity.vo.TradeTrendSummaryExcelVO;
import com.frank.cloud.module.statistics.entity.vo.TradeTrendSummaryRespVO;
import com.frank.cloud.module.statistics.service.AfterSaleStatisticsService;
import com.frank.cloud.module.statistics.service.BrokerageStatisticsService;
import com.frank.cloud.module.statistics.service.TradeOrderStatisticsService;
import com.frank.cloud.module.statistics.service.TradeStatisticsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.util.List;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 交易统计")
@RestController
@RequestMapping("/statistics/trade")
@Validated
@Slf4j
public class TradeStatisticsController {

    @Resource
    private TradeStatisticsService tradeStatisticsService;

    @Resource
    private TradeOrderStatisticsService tradeOrderStatisticsService;

    @Resource
    private AfterSaleStatisticsService afterSaleStatisticsService;

    @Resource
    private BrokerageStatisticsService brokerageStatisticsService;

    /**
     * 获取交易统计
     *
     * @return 交易统计结果
     */
    @GetMapping("/summary")
    @Operation(summary = "获取交易统计")
    @PreAuthorize("@ss.hasPermission('statistics:trade:query')")
    public CommonResult<DataComparisonRespVO<TradeSummaryRespVO>> getTradeSummaryComparison() {
        // 1.1 昨天的数据
        TradeSummaryRespBO yesterdayData = tradeStatisticsService.getTradeSummaryByDays(-1);
        // 1.2 前天的数据（用于对照昨天的数据）
        TradeSummaryRespBO beforeYesterdayData = tradeStatisticsService.getTradeSummaryByDays(-2);

        // 2.1 本月数据
        TradeSummaryRespBO monthData = tradeStatisticsService.getTradeSummaryByMonths(0);
        // 2.2 上月数据（用于对照本月的数据）
        TradeSummaryRespBO lastMonthData = tradeStatisticsService.getTradeSummaryByMonths(-1);
        // 拼接数据
        return success(TradeStatisticsConvert.INSTANCE.convert(yesterdayData, beforeYesterdayData, monthData, lastMonthData));
    }

    /**
     * 获取交易状况统计
     *
     * @param reqVO 交易状况统计请求
     * @return 交易状况统计
     */
    @GetMapping("/analyse")
    @Operation(summary = "获取交易状况统计")
    @PreAuthorize("@ss.hasPermission('statistics:trade:query')")
    public CommonResult<DataComparisonRespVO<TradeTrendSummaryRespVO>> getTradeStatisticsAnalyse(TradeTrendReqVO reqVO) {
        return success(tradeStatisticsService.getTradeStatisticsAnalyse(ArrayUtil.get(reqVO.getTimes(), 0), ArrayUtil.get(reqVO.getTimes(), 1)));
    }

    /**
     * 获取交易状况明细
     *
     * @param reqVO 获取交易状况明细请求
     * @return 交易状况明细
     */
    @GetMapping("/list")
    @Operation(summary = "获取交易状况明细")
    @PreAuthorize("@ss.hasPermission('statistics:trade:query')")
    public CommonResult<List<TradeTrendSummaryRespVO>> getTradeStatisticsList(TradeTrendReqVO reqVO) {
        List<TradeStatisticsDO> list = tradeStatisticsService.getTradeStatisticsList(ArrayUtil.get(reqVO.getTimes(), 0), ArrayUtil.get(reqVO.getTimes(), 1));
        return success(TradeStatisticsConvert.INSTANCE.convertList(list));
    }

    /**
     * 导出交易状况明细 Excel
     *
     * @param reqVO    导出交易状况明细请求
     * @param response HttpServletResponse
     * @throws IOException 导出交易状况明细异常 IOException
     */
    @GetMapping("/export-excel")
    @Operation(summary = "导出交易状况明细 Excel")
    @PreAuthorize("@ss.hasPermission('statistics:trade:export')")
    public void exportTradeStatisticsExcel(TradeTrendReqVO reqVO, HttpServletResponse response) throws IOException {
        List<TradeStatisticsDO> list = tradeStatisticsService.getTradeStatisticsList(ArrayUtil.get(reqVO.getTimes(), 0), ArrayUtil.get(reqVO.getTimes(), 1));
        // 导出 Excel
        List<TradeTrendSummaryRespVO> voList = TradeStatisticsConvert.INSTANCE.convertList(list);
        List<TradeTrendSummaryExcelVO> data = TradeStatisticsConvert.INSTANCE.convertList2(voList);
        ExcelUtils.write(response, "交易状况.xls", "数据", TradeTrendSummaryExcelVO.class, data);
    }

    /**
     * 获取交易订单数量
     *
     * @return 交易订单数量
     */
    @GetMapping("/order-count")
    @Operation(summary = "获取交易订单数量")
    @PreAuthorize("@ss.hasPermission('statistics:trade:query')")
    public CommonResult<TradeOrderCountRespVO> getOrderCount() {
        // 订单统计
        Long undeliveredCount = tradeOrderStatisticsService.getCountByStatusAndDeliveryType(TradeOrderStatusEnum.UNDELIVERED.getStatus(), DeliveryTypeEnum.EXPRESS.getType());
        Long pickUpCount = tradeOrderStatisticsService.getCountByStatusAndDeliveryType(TradeOrderStatusEnum.DELIVERED.getStatus(), DeliveryTypeEnum.PICK_UP.getType());
        // 售后统计
        Long afterSaleApplyCount = afterSaleStatisticsService.getCountByStatus(AfterSaleStatusEnum.APPLY);
        Long auditingWithdrawCount = brokerageStatisticsService.getWithdrawCountByStatus(BrokerageWithdrawStatusEnum.AUDITING);
        // 拼接返回
        return success(TradeStatisticsConvert.INSTANCE.convert(undeliveredCount, pickUpCount, afterSaleApplyCount, auditingWithdrawCount));
    }

    /**
     * 获取交易订单销售额对比
     *
     * @return 交易订单销售额对比
     */
    @GetMapping("/order-comparison")
    @Operation(summary = "获取交易订单销售额对照")
    @PreAuthorize("@ss.hasPermission('statistics:trade:query')")
    public CommonResult<DataComparisonRespVO<TradeOrderSummaryRespVO>> getOrderComparison() {
        return success(tradeOrderStatisticsService.getOrderComparison());
    }

    /**
     * 获取订单量趋势统计
     *
     * @param reqVO 获取订单量趋势统计请求
     * @return 订单量趋势统计
     */
    @GetMapping("/order-count-trend")
    @Operation(summary = "获取订单量趋势统计")
    @PreAuthorize("@ss.hasPermission('statistics:trade:query')")
    public CommonResult<List<DataComparisonRespVO<TradeOrderTrendRespVO>>> getOrderCountTrendComparison(@Valid TradeOrderTrendReqVO reqVO) {
        return success(tradeOrderStatisticsService.getOrderCountTrendComparison(reqVO));
    }
}
