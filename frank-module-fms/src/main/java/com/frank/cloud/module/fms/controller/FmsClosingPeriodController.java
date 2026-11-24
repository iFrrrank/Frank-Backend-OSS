package com.frank.cloud.module.fms.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.module.fms.entity.vo.FmsClosingOverviewRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsClosingQueryReqVO;
import com.frank.cloud.module.fms.service.FmsClosingPeriodService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - FMS 结账期间")
@RestController
@RequestMapping("/fms/closing/period")
@Validated
public class FmsClosingPeriodController {

    @Resource
    private FmsClosingPeriodService closingPeriodService;

    /**
     * 获取当前会计期间
     *
     * @param accountSetId 账套 Id
     * @return 结果
     */
    @GetMapping("/current-month")
    @Operation(summary = "获取当前会计期间")
    public CommonResult<String> getCurrentMonth(@RequestParam("accountSetId") @NotNull Long accountSetId) {
        return success(closingPeriodService.getCurrentMonth(accountSetId, getLoginUserId()));
    }

    /**
     * 获取结账概况
     *
     * @param queryReqVO 查询请求
     * @return 结账期间详情
     */
    @GetMapping("/overview")
    @Operation(summary = "获取结账概况")
    @PreAuthorize("@ss.hasPermission('fms:closing:query')")
    public CommonResult<FmsClosingOverviewRespVO> getClosingOverview(@Valid FmsClosingQueryReqVO queryReqVO) {
        return success(closingPeriodService.getClosingOverview(queryReqVO, getLoginUserId()));
    }

    /**
     * 结账
     *
     * @param queryReqVO 查询请求
     * @return 结账是否成功
     */
    @PutMapping("/close")
    @Operation(summary = "结账")
    @PreAuthorize("@ss.hasPermission('fms:closing:close')")
    public CommonResult<Boolean> closePeriod(@Valid @RequestBody FmsClosingQueryReqVO queryReqVO) {
        closingPeriodService.closePeriod(queryReqVO, getLoginUserId());
        return success(true);
    }

    /**
     * 反结账
     *
     * @param queryReqVO 查询请求
     * @return 反结账是否成功
     */
    @DeleteMapping("/cancel")
    @Operation(summary = "反结账")
    @PreAuthorize("@ss.hasPermission('fms:closing:cancel')")
    public CommonResult<Boolean> cancelClosePeriod(@Valid FmsClosingQueryReqVO queryReqVO) {
        closingPeriodService.cancelClosePeriod(queryReqVO, getLoginUserId());
        return success(true);
    }
}
