package com.frank.cloud.module.fms.controller;

import com.frank.cloud.framework.apilog.core.annotation.ApiAccessLog;
import com.frank.cloud.framework.apilog.core.enums.OperateTypeEnum;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.excel.core.util.ExcelUtils;
import com.frank.cloud.module.fms.entity.vo.FmsIncomeStatementCheckRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsReportFormulaUpdateReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsReportItemRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsReportListReqVO;
import com.frank.cloud.module.fms.service.FmsIncomeStatementService;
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

@Tag(name = "管理后台 - FMS 利润表")
@RestController
@RequestMapping("/fms/report/income-statement")
@Validated
public class FmsIncomeStatementController {

    @Resource
    private FmsIncomeStatementService incomeStatementService;

    /**
     * 获取利润表
     *
     * @param listReqVO 查询利润表请求
     * @return 利润表列表
     */
    @GetMapping("/get")
    @Operation(summary = "获取利润表")
    @PreAuthorize("@ss.hasPermission('fms:report:income-statement:query')")
    public CommonResult<List<FmsReportItemRespVO>> getIncomeStatement(@Valid FmsReportListReqVO listReqVO) {
        return success(incomeStatementService.getIncomeStatement(listReqVO, getLoginUserId()));
    }

    /**
     * 导出利润表
     *
     * @param listReqVO 查询利润表请求
     * @param response  响应
     * @throws IOException IO 异常
     */
    @GetMapping("/export-excel")
    @Operation(summary = "导出利润表")
    @PreAuthorize("@ss.hasPermission('fms:report:income-statement:export')")
    @ApiAccessLog(operateType = OperateTypeEnum.EXPORT)
    public void exportIncomeStatement(@Valid FmsReportListReqVO listReqVO, HttpServletResponse response) throws IOException {
        List<FmsReportItemRespVO> list = incomeStatementService.getIncomeStatement(listReqVO, getLoginUserId());
        ExcelUtils.write(response, "利润表.xls", "利润表", FmsReportItemRespVO.class, list);
    }

    /**
     * 更新利润表公式
     *
     * @param updateReqVO 更新利润表请求
     * @return 更新是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新利润表公式")
    @PreAuthorize("@ss.hasPermission('fms:report:income-statement:update')")
    public CommonResult<Boolean> updateIncomeStatementFormula(@Valid @RequestBody FmsReportFormulaUpdateReqVO updateReqVO) {
        incomeStatementService.updateIncomeStatementFormula(updateReqVO, getLoginUserId());
        return success(true);
    }

    /**
     * 检查利润表
     *
     * @param listReqVO 查询利润表请求
     * @return 利润表详情
     */
    @GetMapping("/check")
    @Operation(summary = "检查利润表")
    @PreAuthorize("@ss.hasPermission('fms:report:income-statement:query')")
    public CommonResult<FmsIncomeStatementCheckRespVO> checkIncomeStatement(@Valid FmsReportListReqVO listReqVO) {
        return success(incomeStatementService.checkIncomeStatement(listReqVO, getLoginUserId()));
    }
}
