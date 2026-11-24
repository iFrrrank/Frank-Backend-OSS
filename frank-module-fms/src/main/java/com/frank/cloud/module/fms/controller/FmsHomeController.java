package com.frank.cloud.module.fms.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.module.fms.entity.vo.FmsHomeMetricDetailRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsHomeRespVO;
import com.frank.cloud.module.fms.service.FmsHomeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - FMS 首页")
@RestController
@RequestMapping("/fms/home")
@Validated
public class FmsHomeController {

    @Resource
    private FmsHomeService homeService;

    /**
     * 获取首页
     *
     * @param accountSetId 账套 Id
     * @return 财务首页详情
     */
    @GetMapping("/get")
    @Operation(summary = "获取首页")
    @Parameter(name = "accountSetId", description = "账套 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('fms:home:query')")
    public CommonResult<FmsHomeRespVO> getHome(@RequestParam("accountSetId") @NotNull Long accountSetId) {
        return success(homeService.getHome(accountSetId, getLoginUserId()));
    }

    /**
     * 获取财务指标明细
     *
     * @param accountSetId 账套 Id
     * @param metricKey    财务指标标识
     * @return 财务首页详情
     */
    @GetMapping("/metric-detail")
    @Operation(summary = "获取财务指标明细")
    @Parameters({
            @Parameter(name = "accountSetId", description = "账套 Id", required = true, example = "1024"),
            @Parameter(name = "metricKey", description = "财务指标标识", required = true, example = "income")
    })
    @PreAuthorize("@ss.hasPermission('fms:home:query')")
    public CommonResult<FmsHomeMetricDetailRespVO> getMetricDetail(
            @RequestParam("accountSetId") @NotNull Long accountSetId,
            @RequestParam("metricKey") @NotBlank String metricKey) {
        return success(homeService.getMetricDetail(accountSetId, metricKey, getLoginUserId()));
    }
}
