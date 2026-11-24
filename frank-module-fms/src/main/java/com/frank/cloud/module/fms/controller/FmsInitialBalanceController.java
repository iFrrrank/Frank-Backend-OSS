package com.frank.cloud.module.fms.controller;

import com.frank.cloud.framework.apilog.core.annotation.ApiAccessLog;
import com.frank.cloud.framework.apilog.core.enums.OperateTypeEnum;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.date.LocalDateTimeUtils;
import com.frank.cloud.framework.common.util.servlet.ServletUtils;
import com.frank.cloud.framework.excel.core.util.ExcelUtils;
import com.frank.cloud.module.fms.entity.FmsAccountSetDO;
import com.frank.cloud.module.fms.entity.vo.FmsInitialBalanceExcelVO;
import com.frank.cloud.module.fms.entity.vo.FmsInitialBalanceRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsInitialBalanceSaveReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsTrialBalanceRespVO;
import com.frank.cloud.module.fms.service.FmsAccountSetService;
import com.frank.cloud.module.fms.service.FmsInitialBalanceService;
import com.frank.cloud.module.fms.utils.FmsInitialBalanceExcelHelper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.io.IOException;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;
import static com.frank.cloud.module.constants.ErrorCodeConstants.INITIAL_BALANCE_IMPORT_TEMPLATE_INVALID;

@Tag(name = "管理后台 - FMS 初始余额")
@RestController
@RequestMapping("/fms/config/initial-balance")
@Validated
public class FmsInitialBalanceController {

    @Resource
    private FmsInitialBalanceService initialBalanceService;

    @Resource
    private FmsAccountSetService accountSetService;

    /**
     * 获取初始余额列表
     *
     * @param accountSetId 账套 Id
     * @param subjectType  科目类型
     * @return 期初余额列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取初始余额列表")
    @Parameter(name = "accountSetId", description = "账套 Id", required = true, example = "1024")
    @Parameter(name = "subjectType", description = "科目类型", required = true, example = "1")
    @PreAuthorize("@ss.hasPermission('fms:config:initial-balance:query')")
    public CommonResult<List<FmsInitialBalanceRespVO>> getInitialBalanceList(
            @RequestParam("accountSetId") @NotNull Long accountSetId,
            @RequestParam("subjectType") @NotNull Integer subjectType) {
        return success(initialBalanceService.getInitialBalanceList(accountSetId, subjectType, getLoginUserId()));
    }

    /**
     * 保存初始余额
     *
     * @param saveReqVO 保存期初余额请求
     * @return 保存是否成功
     */
    @PutMapping("/save")
    @Operation(summary = "保存初始余额")
    @PreAuthorize("@ss.hasPermission('fms:config:initial-balance:update')")
    public CommonResult<Boolean> saveInitialBalance(@Valid @RequestBody FmsInitialBalanceSaveReqVO saveReqVO) {
        initialBalanceService.saveInitialBalance(saveReqVO, getLoginUserId());
        return success(true);
    }

    /**
     * 获取试算平衡结果
     *
     * @param accountSetId 账套 Id
     * @return 期初余额详情
     */
    @GetMapping("/trial-balance")
    @Operation(summary = "获取试算平衡结果")
    @Parameter(name = "accountSetId", description = "账套 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('fms:config:initial-balance:query')")
    public CommonResult<FmsTrialBalanceRespVO> getTrialBalance(@RequestParam("accountSetId") @NotNull Long accountSetId) {
        return success(initialBalanceService.getTrialBalance(accountSetId, getLoginUserId()));
    }

    /**
     * 导出初始余额
     *
     * @param accountSetId 账套 Id
     * @param response     响应
     * @throws IOException IO 异常
     */
    @GetMapping("/export-excel")
    @Operation(summary = "导出初始余额")
    @Parameter(name = "accountSetId", description = "账套 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('fms:config:initial-balance:export')")
    @ApiAccessLog(operateType = OperateTypeEnum.EXPORT)
    public void exportInitialBalance(@RequestParam("accountSetId") @NotNull Long accountSetId, HttpServletResponse response) throws IOException {
        // 1. 读取初始余额列表，并展开为 Excel 行
        List<FmsInitialBalanceExcelVO> rows = FmsInitialBalanceExcelHelper.toRows(initialBalanceService.getInitialBalanceList(accountSetId, null, getLoginUserId()), true);
        // 2. 输出 Excel
        ExcelUtils.write(response, "财务初始余额.xlsx", "财务初始余额", FmsInitialBalanceExcelVO.class, rows);
    }

    /**
     * 获取初始余额导入模板
     *
     * @param accountSetId 账套 Id
     * @param response     响应
     * @throws IOException IO 异常
     */
    @GetMapping("/get-import-template")
    @Operation(summary = "获取初始余额导入模板")
    @Parameter(name = "accountSetId", description = "账套 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('fms:config:initial-balance:import')")
    @ApiAccessLog(operateType = OperateTypeEnum.EXPORT)
    public void getInitialBalanceImportTemplate(@RequestParam("accountSetId") @NotNull Long accountSetId, HttpServletResponse response) throws IOException {
        // 1. 读取初始余额列表，并展开为 Excel 行
        Long userId = getLoginUserId();
        List<FmsInitialBalanceRespVO> initialBalances = initialBalanceService.getInitialBalanceList(accountSetId, null, userId);
        List<FmsInitialBalanceExcelVO> rows = FmsInitialBalanceExcelHelper.toRows(initialBalances, false);
        // 2. 生成导入模板，一月启用时只需要录入期初余额
        FmsAccountSetDO accountSet = accountSetService.validateAccountSetReadPermission(accountSetId, userId);
        byte[] content = FmsInitialBalanceExcelHelper.writeTemplate(rows, LocalDateTimeUtils.isJanuary(accountSet.getStartTime()));
        // 3. 写入响应
        ServletUtils.writeAttachment(response, "财务初始余额导入模板.xlsx", content);
    }

    /**
     * 导入初始余额
     *
     * @param accountSetId 账套 Id
     * @param file         导入文件
     * @return 导入响应
     * @throws IOException IO 异常
     */
    @PostMapping("/import")
    @Operation(summary = "导入初始余额")
    @Parameter(name = "accountSetId", description = "账套 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('fms:config:initial-balance:import')")
    @ApiAccessLog(operateType = OperateTypeEnum.IMPORT)
    public CommonResult<Integer> importInitialBalance(@RequestParam("accountSetId") @NotNull Long accountSetId, @RequestParam("file") MultipartFile file) throws IOException {
        // 1. 读取 Excel
        List<FmsInitialBalanceExcelVO> rows;
        try {
            rows = FmsInitialBalanceExcelHelper.read(file);
        } catch (IllegalArgumentException | IOException ex) {
            throw exception(INITIAL_BALANCE_IMPORT_TEMPLATE_INVALID);
        }
        // 2. 导入数据
        return success(initialBalanceService.importInitialBalance(accountSetId, rows, getLoginUserId()));
    }
}
