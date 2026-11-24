package com.frank.cloud.module.fms.controller;

import com.frank.cloud.framework.apilog.core.annotation.ApiAccessLog;
import com.frank.cloud.framework.apilog.core.enums.OperateTypeEnum;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.excel.core.util.ExcelUtils;
import com.frank.cloud.module.fms.entity.vo.FmsBalanceSheetCheckRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsBalanceSheetRowRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsReportFormulaUpdateReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsReportListReqVO;
import com.frank.cloud.module.fms.service.FmsBalanceSheetService;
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

@Tag(name = "管理后台 - FMS 资产负债表")
@RestController
@RequestMapping("/fms/report/balance-sheet")
@Validated
public class FmsBalanceSheetController {

    @Resource
    private FmsBalanceSheetService balanceSheetService;

    /**
     * 获取资产负债表
     *
     * @param listReqVO 查询资产负债表请求
     * @return 资产负债表列表
     */
    @GetMapping("/get")
    @Operation(summary = "获取资产负债表")
    @PreAuthorize("@ss.hasPermission('fms:report:balance-sheet:query')")
    public CommonResult<List<FmsBalanceSheetRowRespVO>> getBalanceSheet(@Valid FmsReportListReqVO listReqVO) {
        return success(balanceSheetService.getBalanceSheet(listReqVO, getLoginUserId()));
    }

    /**
     * 导出资产负债表
     *
     * @param listReqVO 查询资产负债表请求
     * @param response  响应
     * @throws IOException IO 异常
     */
    @GetMapping("/export-excel")
    @Operation(summary = "导出资产负债表")
    @PreAuthorize("@ss.hasPermission('fms:report:balance-sheet:export')")
    @ApiAccessLog(operateType = OperateTypeEnum.EXPORT)
    public void exportBalanceSheet(@Valid FmsReportListReqVO listReqVO,
                                   HttpServletResponse response) throws IOException {
        List<FmsBalanceSheetRowRespVO> list = balanceSheetService.getBalanceSheet(listReqVO, getLoginUserId());
        ExcelUtils.write(response, "资产负债表.xls", "资产负债表", FmsBalanceSheetRowRespVO.class, list);
    }

    /**
     * 更新资产负债表公式
     *
     * @param updateReqVO 更新资产负债表请求
     * @return 更新是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新资产负债表公式")
    @PreAuthorize("@ss.hasPermission('fms:report:balance-sheet:update')")
    public CommonResult<Boolean> updateBalanceSheetFormula(@Valid @RequestBody FmsReportFormulaUpdateReqVO updateReqVO) {
        balanceSheetService.updateBalanceSheetFormula(updateReqVO, getLoginUserId());
        return success(true);
    }

    /**
     * 检查资产负债表
     *
     * @param listReqVO 查询资产负债表请求
     * @return 资产负债表详情
     */
    @GetMapping("/check")
    @Operation(summary = "检查资产负债表")
    @PreAuthorize("@ss.hasPermission('fms:report:balance-sheet:query')")
    public CommonResult<FmsBalanceSheetCheckRespVO> checkBalanceSheet(@Valid FmsReportListReqVO listReqVO) {
        return success(balanceSheetService.checkBalanceSheet(listReqVO, getLoginUserId()));
    }
}
