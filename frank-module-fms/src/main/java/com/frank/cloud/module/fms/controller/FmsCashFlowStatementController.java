package com.frank.cloud.module.fms.controller;

import com.frank.cloud.framework.apilog.core.annotation.ApiAccessLog;
import com.frank.cloud.framework.apilog.core.enums.OperateTypeEnum;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.excel.core.util.ExcelUtils;
import com.frank.cloud.module.fms.entity.vo.FmsCashFlowAdjustmentRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsCashFlowAdjustmentUpdateReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsCashFlowCheckRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsCashFlowStatementUpdateReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsReportFormulaUpdateReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsReportItemRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsReportListReqVO;
import com.frank.cloud.module.fms.service.FmsCashFlowStatementService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.util.List;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - FMS 现金流量表")
@RestController
@RequestMapping("/fms/report/cash-flow-statement")
@Validated
public class FmsCashFlowStatementController {

    @Resource
    private FmsCashFlowStatementService cashFlowStatementService;

    /**
     * 获取现金流量表
     *
     * @param listReqVO 查询现金流量表请求
     * @return 现金流量表列表
     */
    @GetMapping("/get")
    @Operation(summary = "获取现金流量表")
    @PreAuthorize("@ss.hasPermission('fms:report:cash-flow-statement:query')")
    public CommonResult<List<FmsReportItemRespVO>> getCashFlowStatement(@Valid FmsReportListReqVO listReqVO) {
        return success(cashFlowStatementService.getCashFlowStatement(listReqVO, getLoginUserId()));
    }

    /**
     * 导出现金流量表
     *
     * @param listReqVO 查询现金流量表请求
     * @param response  响应
     * @throws IOException IO 异常
     */
    @GetMapping("/export-excel")
    @Operation(summary = "导出现金流量表")
    @PreAuthorize("@ss.hasPermission('fms:report:cash-flow-statement:export')")
    @ApiAccessLog(operateType = OperateTypeEnum.EXPORT)
    public void exportCashFlowStatement(@Valid FmsReportListReqVO listReqVO, HttpServletResponse response) throws IOException {
        List<FmsReportItemRespVO> list = cashFlowStatementService.getCashFlowStatement(listReqVO, getLoginUserId());
        ExcelUtils.write(response, "现金流量表.xls", "现金流量表", FmsReportItemRespVO.class, list);
    }

    /**
     * 更新现金流量表
     *
     * @param updateReqVO 更新现金流量表请求
     * @return 更新是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新现金流量表")
    @PreAuthorize("@ss.hasPermission('fms:report:cash-flow-statement:update')")
    public CommonResult<Boolean> updateCashFlowStatement(@Valid @RequestBody FmsCashFlowStatementUpdateReqVO updateReqVO) {
        cashFlowStatementService.updateCashFlowStatement(updateReqVO, getLoginUserId());
        return success(true);
    }

    /**
     * 检查现金流量表
     *
     * @param listReqVO 查询现金流量表请求
     * @return 现金流量表详情
     */
    @GetMapping("/check")
    @Operation(summary = "检查现金流量表")
    @PreAuthorize("@ss.hasPermission('fms:report:cash-flow-statement:query')")
    public CommonResult<FmsCashFlowCheckRespVO> checkCashFlowStatement(@Valid FmsReportListReqVO listReqVO) {
        return success(cashFlowStatementService.checkCashFlowStatement(listReqVO, getLoginUserId()));
    }

    /**
     * 获取现金流量辅助数据列表
     *
     * @param listReqVO 查询现金流量表请求
     * @return 现金流量表列表
     */
    @GetMapping("/adjustment/list")
    @Operation(summary = "获取现金流量辅助数据列表")
    @PreAuthorize("@ss.hasPermission('fms:report:cash-flow-statement:query')")
    public CommonResult<List<FmsCashFlowAdjustmentRespVO>> getCashFlowAdjustmentList(@Valid FmsReportListReqVO listReqVO) {
        return success(cashFlowStatementService.getCashFlowAdjustmentList(listReqVO, getLoginUserId()));
    }

    /**
     * 更新现金流量辅助数据
     *
     * @param updateReqVO 更新现金流量表请求
     * @return 更新是否成功
     */
    @PutMapping("/adjustment/update")
    @Operation(summary = "更新现金流量辅助数据")
    @PreAuthorize("@ss.hasPermission('fms:report:cash-flow-statement:update')")
    public CommonResult<Boolean> updateCashFlowAdjustment(@Valid @RequestBody FmsCashFlowAdjustmentUpdateReqVO updateReqVO) {
        cashFlowStatementService.updateCashFlowAdjustment(updateReqVO, getLoginUserId());
        return success(true);
    }

    /**
     * 更新现金流量辅助数据公式
     *
     * @param updateReqVO 更新现金流量表请求
     * @return 更新是否成功
     */
    @PutMapping("/adjustment/update-formula")
    @Operation(summary = "更新现金流量辅助数据公式")
    @PreAuthorize("@ss.hasPermission('fms:report:cash-flow-statement:update')")
    public CommonResult<Boolean> updateCashFlowAdjustmentFormula(@Valid @RequestBody FmsReportFormulaUpdateReqVO updateReqVO) {
        cashFlowStatementService.updateCashFlowAdjustmentFormula(updateReqVO, getLoginUserId());
        return success(true);
    }
}
