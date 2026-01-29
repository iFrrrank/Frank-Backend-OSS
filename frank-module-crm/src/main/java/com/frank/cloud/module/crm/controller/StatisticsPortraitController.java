package com.frank.cloud.module.crm.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.module.crm.entity.vo.StatisticCustomerAreaRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticCustomerIndustryRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticCustomerLevelRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticCustomerSourceRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsPortraitReqVO;
import com.frank.cloud.module.crm.service.StatisticsPortraitService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - CRM 客户画像")
@RestController
@RequestMapping("/crm/statistics-portrait")
@Validated
public class StatisticsPortraitController {

    @Resource
    private StatisticsPortraitService statisticsPortraitService;

    /**
     * 获取客户地区统计数据
     *
     * @param reqVO 客户地区统计请求
     * @return 客户地区统计数据
     */
    @GetMapping("/get-customer-area-summary")
    @Operation(summary = "获取客户地区统计数据", description = "用于【城市分布分析】页面")
    @PreAuthorize("@ss.hasPermission('crm:statistics-portrait:query')")
    public CommonResult<List<StatisticCustomerAreaRespVO>> getCustomerAreaSummary(@Valid StatisticsPortraitReqVO reqVO) {
        return success(statisticsPortraitService.getCustomerSummaryByArea(reqVO));
    }

    /**
     * 获取客户行业统计数据
     *
     * @param reqVO 客户行业统计请求
     * @return 客户行业统计数据
     */
    @GetMapping("/get-customer-industry-summary")
    @Operation(summary = "获取客户行业统计数据", description = "用于【客户行业分析】页面")
    @PreAuthorize("@ss.hasPermission('crm:statistics-portrait:query')")
    public CommonResult<List<StatisticCustomerIndustryRespVO>> getCustomerIndustrySummary(@Valid StatisticsPortraitReqVO reqVO) {
        return success(statisticsPortraitService.getCustomerSummaryByIndustry(reqVO));
    }

    /**
     * 获取客户级别统计数据
     *
     * @param reqVO 客户级别统计请求
     * @return 客户级别统计数据
     */
    @GetMapping("/get-customer-level-summary")
    @Operation(summary = "获取客户级别统计数据", description = "用于【客户级别分析】页面")
    @PreAuthorize("@ss.hasPermission('crm:statistics-portrait:query')")
    public CommonResult<List<StatisticCustomerLevelRespVO>> getCustomerLevelSummary(@Valid StatisticsPortraitReqVO reqVO) {
        return success(statisticsPortraitService.getCustomerSummaryByLevel(reqVO));
    }

    /**
     * 获取客户来源统计数据
     *
     * @param reqVO 客户来源统计请求
     * @return 客户来源统计数据
     */
    @GetMapping("/get-customer-source-summary")
    @Operation(summary = "获取客户来源统计数据", description = "用于【客户来源分析】页面")
    @PreAuthorize("@ss.hasPermission('crm:statistics-portrait:query')")
    public CommonResult<List<StatisticCustomerSourceRespVO>> getCustomerSourceSummary(@Valid StatisticsPortraitReqVO reqVO) {
        return success(statisticsPortraitService.getCustomerSummaryBySource(reqVO));
    }
}
