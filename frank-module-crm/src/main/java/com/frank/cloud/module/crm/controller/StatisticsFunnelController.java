package com.frank.cloud.module.crm.controller;

import cn.hutool.extra.spring.SpringUtil;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.crm.entity.BusinessDO;
import com.frank.cloud.module.crm.entity.vo.BusinessRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticFunnelSummaryRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsBusinessInversionRateSummaryByDateRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsBusinessSummaryByDateRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsBusinessSummaryByEndStatusRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsFunnelReqVO;
import com.frank.cloud.module.crm.service.StatisticsFunnelService;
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

@Tag(name = "管理后台 - CRM 销售漏斗")
@RestController
@RequestMapping("/crm/statistics-funnel")
@Validated
public class StatisticsFunnelController {

    @Resource
    private StatisticsFunnelService funnelService;

    /**
     * 获取销售漏斗统计数据
     *
     * @param reqVO 销售漏斗统计分析请求
     * @return 销售漏斗统计分析请求结果
     */
    @GetMapping("/get-funnel-summary")
    @Operation(summary = "获取销售漏斗统计数据", description = "用于【销售漏斗】页面的【销售漏斗分析】")
    @PreAuthorize("@ss.hasPermission('crm:statistics-funnel:query')")
    public CommonResult<StatisticFunnelSummaryRespVO> getFunnelSummary(@Valid StatisticsFunnelReqVO reqVO) {
        return success(funnelService.getFunnelSummary(reqVO));
    }

    /**
     * 获取商机结束状态统计
     *
     * @param reqVO 商机结束状态统计分析请求
     * @return 商机结束状态统计分析结果
     */
    @GetMapping("/get-business-summary-by-end-status")
    @Operation(summary = "获取商机结束状态统计", description = "用于【销售漏斗】页面的【销售漏斗分析】")
    @PreAuthorize("@ss.hasPermission('crm:statistics-funnel:query')")
    public CommonResult<List<StatisticsBusinessSummaryByEndStatusRespVO>> getBusinessSummaryByEndStatus(@Valid StatisticsFunnelReqVO reqVO) {
        return success(funnelService.getBusinessSummaryByEndStatus(reqVO));
    }

    /**
     * 获取新增商机分析（按日期）
     *
     * @param reqVO 新增商机分析请求
     * @return 新增商机分析结果
     */
    @GetMapping("/get-business-summary-by-date")
    @Operation(summary = "获取新增商机分析（按日期）", description = "用于【销售漏斗】页面")
    @PreAuthorize("@ss.hasPermission('crm:statistics-funnel:query')")
    public CommonResult<List<StatisticsBusinessSummaryByDateRespVO>> getBusinessSummaryByDate(@Valid StatisticsFunnelReqVO reqVO) {
        return success(funnelService.getBusinessSummaryByDate(reqVO));
    }

    /**
     * 获取商机转化率分析（按日期）
     *
     * @param reqVO 商机转化率分析请求
     * @return 商机转化率分析结果
     */
    @GetMapping("/get-business-inversion-rate-summary-by-date")
    @Operation(summary = "获取商机转化率分析（按日期）", description = "用于【销售漏斗】页面")
    @PreAuthorize("@ss.hasPermission('crm:statistics-funnel:query')")
    public CommonResult<List<StatisticsBusinessInversionRateSummaryByDateRespVO>> getBusinessInversionRateSummaryByDate(@Valid StatisticsFunnelReqVO reqVO) {
        return success(funnelService.getBusinessInversionRateSummaryByDate(reqVO));
    }

    /**
     * 获取商机分页列表（按日期）
     *
     * @param pageVO 商机分页请求
     * @return 商机分页列表
     */
    @GetMapping("/get-business-page-by-date")
    @Operation(summary = "获取商机分页列表（按日期）", description = "用于【销售漏斗】页面的【新增商机分析】")
    @PreAuthorize("@ss.hasPermission('crm:business:query')")
    public CommonResult<PageResult<BusinessRespVO>> getBusinessPageByDate(@Valid StatisticsFunnelReqVO pageVO) {
        PageResult<BusinessDO> pageResult = funnelService.getBusinessPageByDate(pageVO);
        return success(new PageResult<>(buildBusinessDetailList(pageResult.getList()), pageResult.getTotal()));
    }

    /**
     * 构建商机详情列表
     *
     * @param list 商机列表
     * @return 商机详情列表
     */
    private List<BusinessRespVO> buildBusinessDetailList(List<BusinessDO> list) {
        return SpringUtil.getBean(BusinessController.class).buildBusinessDetailList(list);
    }
}
