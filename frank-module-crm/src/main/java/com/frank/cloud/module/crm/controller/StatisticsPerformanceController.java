package com.frank.cloud.module.crm.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.module.crm.entity.vo.StatisticsPerformanceReqVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsPerformanceRespVO;
import com.frank.cloud.module.crm.service.StatisticsPerformanceService;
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

@Tag(name = "管理后台 - CRM 员工业绩统计")
@RestController
@RequestMapping("/crm/statistics-performance")
@Validated
public class StatisticsPerformanceController {

    @Resource
    private StatisticsPerformanceService performanceService;

    /**
     * 合同数量统计
     *
     * @param performanceReqVO 合同数量统计请求
     * @return 合同数量统计结果
     */
    @GetMapping("/get-contract-count-performance")
    @Operation(summary = "合同数量统计", description = "用于【合同数量分析】页面")
    @PreAuthorize("@ss.hasPermission('crm:statistics-performance:query')")
    public CommonResult<List<StatisticsPerformanceRespVO>> getContractCountPerformance(@Valid StatisticsPerformanceReqVO performanceReqVO) {
        return success(performanceService.getContractCountPerformance(performanceReqVO));
    }

    /**
     * 合同金额统计
     *
     * @param performanceReqVO 合同金额统计请求
     * @return 合同金额统计结果
     */
    @GetMapping("/get-contract-price-performance")
    @Operation(summary = "合同金额统计")
    @PreAuthorize("@ss.hasPermission('crm:statistics-performance:query')")
    public CommonResult<List<StatisticsPerformanceRespVO>> getContractPriceStaffPerformance(@Valid StatisticsPerformanceReqVO performanceReqVO) {
        return success(performanceService.getContractPricePerformance(performanceReqVO));
    }

    /**
     * 回款金额统计
     *
     * @param performanceReqVO 回款金额统计请求
     * @return 回款金额结果
     */
    @GetMapping("/get-receivable-price-performance")
    @Operation(summary = "回款金额统计")
    @PreAuthorize("@ss.hasPermission('crm:statistics-performance:query')")
    public CommonResult<List<StatisticsPerformanceRespVO>> getReceivablePriceStaffPerformance(@Valid StatisticsPerformanceReqVO performanceReqVO) {
        return success(performanceService.getReceivablePricePerformance(performanceReqVO));
    }
}
