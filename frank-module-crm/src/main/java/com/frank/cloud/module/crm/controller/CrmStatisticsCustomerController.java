package com.frank.cloud.module.crm.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsCustomerContractSummaryRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsCustomerDealCycleByAreaRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsCustomerDealCycleByDateRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsCustomerDealCycleByProductRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsCustomerDealCycleByUserRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsCustomerReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsCustomerSummaryByDateRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsCustomerSummaryByUserRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsFollowUpSummaryByDateRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsFollowUpSummaryByTypeRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsFollowUpSummaryByUserRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsPoolSummaryByDateRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsPoolSummaryByUserRespVO;
import com.frank.cloud.module.crm.service.CrmStatisticsCustomerService;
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

@Tag(name = "管理后台 - CRM 客户统计")
@RestController
@RequestMapping("/crm/statistics-customer")
@Validated
public class CrmStatisticsCustomerController {

    @Resource
    private CrmStatisticsCustomerService customerService;

    /**
     * 获取客户总量分析（按日期）
     *
     * @param reqVO 客户总量分析请求
     * @return 客户总量分析结果
     */
    @GetMapping("/get-customer-summary-by-date")
    @Operation(summary = "获取客户总量分析（按日期）")
    @PreAuthorize("@ss.hasPermission('crm:statistics-customer:query')")
    public CommonResult<List<CrmStatisticsCustomerSummaryByDateRespVO>> getCustomerSummaryByDate(@Valid CrmStatisticsCustomerReqVO reqVO) {
        return success(customerService.getCustomerSummaryByDate(reqVO));
    }

    /**
     * 获取客户总量分析（按用户）
     *
     * @param reqVO 客户总量分析请求
     * @return 客户总量分析结果
     */
    @GetMapping("/get-customer-summary-by-user")
    @Operation(summary = "获取客户总量分析（按用户）")
    @PreAuthorize("@ss.hasPermission('crm:statistics-customer:query')")
    public CommonResult<List<CrmStatisticsCustomerSummaryByUserRespVO>> getCustomerSummaryByUser(@Valid CrmStatisticsCustomerReqVO reqVO) {
        return success(customerService.getCustomerSummaryByUser(reqVO));
    }

    /**
     * 获取客户跟进次数分析（按日期）
     *
     * @param reqVO 客户跟进次数分析请求
     * @return 客户跟进次数分析结果
     */
    @GetMapping("/get-follow-up-summary-by-date")
    @Operation(summary = "获取客户跟进次数分析（按日期）")
    @PreAuthorize("@ss.hasPermission('crm:statistics-customer:query')")
    public CommonResult<List<CrmStatisticsFollowUpSummaryByDateRespVO>> getFollowupSummaryByDate(@Valid CrmStatisticsCustomerReqVO reqVO) {
        return success(customerService.getFollowUpSummaryByDate(reqVO));
    }

    /**
     * 获取客户跟进次数分析（按用户）
     *
     * @param reqVO 客户跟进次数分析请求
     * @return 客户跟进次数分析结果
     */
    @GetMapping("/get-follow-up-summary-by-user")
    @Operation(summary = "获取客户跟进次数分析（按用户）")
    @PreAuthorize("@ss.hasPermission('crm:statistics-customer:query')")
    public CommonResult<List<CrmStatisticsFollowUpSummaryByUserRespVO>> getFollowUpSummaryByUser(@Valid CrmStatisticsCustomerReqVO reqVO) {
        return success(customerService.getFollowUpSummaryByUser(reqVO));
    }

    /**
     * 获取客户跟进次数分析（按类型）
     *
     * @param reqVO 客户跟进次数分析请求
     * @return 客户跟进次数分析结果
     */
    @GetMapping("/get-follow-up-summary-by-type")
    @Operation(summary = "获取客户跟进次数分析（按类型）")
    @PreAuthorize("@ss.hasPermission('crm:statistics-customer:query')")
    public CommonResult<List<CrmStatisticsFollowUpSummaryByTypeRespVO>> getFollowUpSummaryByType(@Valid CrmStatisticsCustomerReqVO reqVO) {
        return success(customerService.getFollowUpSummaryByType(reqVO));
    }

    /**
     * 获取客户的首次合同、回款信息列表
     *
     * @param reqVO 客户请求
     * @return 客户的首次合同、回款信息列表
     */
    @GetMapping("/get-contract-summary")
    @Operation(summary = "获取客户的首次合同、回款信息列表", description = "用于【客户转化率】页面")
    @PreAuthorize("@ss.hasPermission('crm:statistics-customer:query')")
    public CommonResult<List<CrmStatisticsCustomerContractSummaryRespVO>> getContractSummary(@Valid CrmStatisticsCustomerReqVO reqVO) {
        return success(customerService.getContractSummary(reqVO));
    }

    /**
     * 获取公海客户分析（按日期）
     *
     * @param reqVO 公海客户分析请求
     * @return 公海客户分析结果
     */
    @GetMapping("/get-pool-summary-by-date")
    @Operation(summary = "获取公海客户分析（按日期）")
    @PreAuthorize("@ss.hasPermission('crm:statistics-customer:query')")
    public CommonResult<List<CrmStatisticsPoolSummaryByDateRespVO>> getPoolSummaryByDate(@Valid CrmStatisticsCustomerReqVO reqVO) {
        return success(customerService.getPoolSummaryByDate(reqVO));
    }

    /**
     * 获取公海客户分析（按用户）
     *
     * @param reqVO 公海客户分析请求
     * @return 公海客户分析结果
     */
    @GetMapping("/get-pool-summary-by-user")
    @Operation(summary = "获取公海客户分析（按用户）")
    @PreAuthorize("@ss.hasPermission('crm:statistics-customer:query')")
    public CommonResult<List<CrmStatisticsPoolSummaryByUserRespVO>> getPoolSummaryByUser(@Valid CrmStatisticsCustomerReqVO reqVO) {
        return success(customerService.getPoolSummaryByUser(reqVO));
    }

    /**
     * 获取客户成交周期（按日期）
     *
     * @param reqVO 客户成交周期请求
     * @return 客户成交周期
     */
    @GetMapping("/get-customer-deal-cycle-by-date")
    @Operation(summary = "获取客户成交周期（按日期）")
    @PreAuthorize("@ss.hasPermission('crm:statistics-customer:query')")
    public CommonResult<List<CrmStatisticsCustomerDealCycleByDateRespVO>> getCustomerDealCycleByDate(@Valid CrmStatisticsCustomerReqVO reqVO) {
        return success(customerService.getCustomerDealCycleByDate(reqVO));
    }

    /**
     * 获取客户成交周期（按用户）
     *
     * @param reqVO 客户成交周期请求
     * @return 客户成交周期结果
     */
    @GetMapping("/get-customer-deal-cycle-by-user")
    @Operation(summary = "获取客户成交周期（按用户）")
    @PreAuthorize("@ss.hasPermission('crm:statistics-customer:query')")
    public CommonResult<List<CrmStatisticsCustomerDealCycleByUserRespVO>> getCustomerDealCycleByUser(@Valid CrmStatisticsCustomerReqVO reqVO) {
        return success(customerService.getCustomerDealCycleByUser(reqVO));
    }

    /**
     * 获取客户成交周期（按地区）
     *
     * @param reqVO 客户成交周期请求
     * @return 客户成交周期结果
     */
    @GetMapping("/get-customer-deal-cycle-by-area")
    @Operation(summary = "获取客户成交周期（按地区）")
    @PreAuthorize("@ss.hasPermission('crm:statistics-customer:query')")
    public CommonResult<List<CrmStatisticsCustomerDealCycleByAreaRespVO>> getCustomerDealCycleByArea(@Valid CrmStatisticsCustomerReqVO reqVO) {
        return success(customerService.getCustomerDealCycleByArea(reqVO));
    }

    /**
     * 获取客户成交周期（按产品）
     *
     * @param reqVO 客户成交周期请求
     * @return 客户成交周期结果
     */
    @GetMapping("/get-customer-deal-cycle-by-product")
    @Operation(summary = "获取客户成交周期（按产品）")
    @PreAuthorize("@ss.hasPermission('crm:statistics-customer:query')")
    public CommonResult<List<CrmStatisticsCustomerDealCycleByProductRespVO>> getCustomerDealCycleByProduct(@Valid CrmStatisticsCustomerReqVO reqVO) {
        return success(customerService.getCustomerDealCycleByProduct(reqVO));
    }
}
