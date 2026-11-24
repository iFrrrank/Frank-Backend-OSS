package com.frank.cloud.module.fms.controller;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.apilog.core.annotation.ApiAccessLog;
import com.frank.cloud.framework.apilog.core.enums.OperateTypeEnum;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.framework.excel.core.util.ExcelUtils;
import com.frank.cloud.module.fms.entity.FmsSubjectDO;
import com.frank.cloud.module.fms.entity.vo.FmsLedgerAuxiliaryBalanceRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsLedgerAuxiliaryDetailRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsLedgerAuxiliaryListReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsLedgerDetailExportRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsLedgerDetailRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsLedgerGeneralRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsLedgerListReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsLedgerMultiColumnRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsLedgerQuantityDetailRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsLedgerQuantityGeneralRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsLedgerSubjectBalanceRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsSubjectRespVO;
import com.frank.cloud.module.fms.service.FmsLedgerService;
import com.frank.cloud.module.fms.utils.FmsLedgerMultiColumnExcelHelper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - FMS 账簿")
@RestController
@RequestMapping("/fms/ledger")
@Validated
public class FmsLedgerController {

    @Resource
    private FmsLedgerService ledgerService;

    /**
     * 获取明细账
     *
     * @param listReqVO 查询账簿请求
     * @return 账簿列表
     */
    @GetMapping("/detail/list")
    @Operation(summary = "获取明细账")
    @PreAuthorize("@ss.hasPermission('fms:ledger:detail:query')")
    public CommonResult<List<FmsLedgerDetailRespVO>> getDetailList(@Valid FmsLedgerListReqVO listReqVO) {
        return success(ledgerService.getDetailList(listReqVO, getLoginUserId()));
    }

    /**
     * 获取指定期间有发生额的明细账科目
     *
     * @param listReqVO 查询账簿请求
     * @return 账簿列表
     */
    @GetMapping("/detail/subject-list")
    @Operation(summary = "获取指定期间有发生额的明细账科目")
    public CommonResult<List<FmsSubjectRespVO>> getDetailSubjectList(@Valid FmsLedgerListReqVO listReqVO) {
        List<FmsSubjectDO> list = ledgerService.getDetailSubjectList(listReqVO, getLoginUserId());
        return success(convertList(list, subject -> new FmsSubjectRespVO().setId(subject.getId())
                .setParentId(subject.getParentId()).setCode(subject.getCode()).setName(subject.getName())
                .setType(subject.getType()).setBalanceDirection(subject.getBalanceDirection())
                .setStatus(subject.getStatus()).setLevel(subject.getLevel())
                .setAuxiliaryTypeIds(subject.getAuxiliaryTypeIds()).setQuantityAccounting(subject.getQuantityAccounting())
                .setQuantityUnit(subject.getQuantityUnit())));
    }

    /**
     * 导出明细账
     *
     * @param listReqVO 查询账簿请求
     * @param response  响应
     * @throws IOException IO 异常
     */
    @GetMapping("/detail/export-excel")
    @Operation(summary = "导出明细账")
    @PreAuthorize("@ss.hasPermission('fms:ledger:detail:export')")
    @ApiAccessLog(operateType = OperateTypeEnum.EXPORT)
    public void exportDetail(@Valid FmsLedgerListReqVO listReqVO, HttpServletResponse response) throws IOException {
        List<FmsLedgerDetailExportRespVO> rows = convertList(ledgerService.getDetailList(listReqVO, getLoginUserId()), item ->
                BeanUtils.toBean(item, FmsLedgerDetailExportRespVO.class).setSubject(item.getSubjectCode() + " " + item.getSubjectName()));
        ExcelUtils.write(response, "明细账.xls", "明细账", FmsLedgerDetailExportRespVO.class, rows);
    }

    /**
     * 获取总账
     *
     * @param listReqVO 查询账簿请求
     * @return 账簿列表
     */
    @GetMapping("/general/list")
    @Operation(summary = "获取总账")
    @PreAuthorize("@ss.hasPermission('fms:ledger:general:query')")
    public CommonResult<List<FmsLedgerGeneralRespVO>> getGeneralList(@Valid FmsLedgerListReqVO listReqVO) {
        return success(ledgerService.getGeneralList(listReqVO, getLoginUserId()));
    }

    /**
     * 导出总账
     *
     * @param listReqVO 查询账簿请求
     * @param response  响应
     * @throws IOException IO 异常
     */
    @GetMapping("/general/export-excel")
    @Operation(summary = "导出总账")
    @PreAuthorize("@ss.hasPermission('fms:ledger:general:export')")
    @ApiAccessLog(operateType = OperateTypeEnum.EXPORT)
    public void exportGeneral(@Valid FmsLedgerListReqVO listReqVO, HttpServletResponse response) throws IOException {
        ExcelUtils.write(response, "总账.xls", "总账", FmsLedgerGeneralRespVO.class,
                ledgerService.getGeneralList(listReqVO, getLoginUserId()));
    }

    /**
     * 获取科目余额表
     *
     * @param listReqVO 查询账簿请求
     * @return 账簿列表
     */
    @GetMapping("/subject-balance/list")
    @Operation(summary = "获取科目余额表")
    @PreAuthorize("@ss.hasPermission('fms:ledger:subject-balance:query')")
    public CommonResult<List<FmsLedgerSubjectBalanceRespVO>> getSubjectBalanceList(@Valid FmsLedgerListReqVO listReqVO) {
        return success(ledgerService.getSubjectBalanceList(listReqVO, getLoginUserId()));
    }

    /**
     * 导出科目余额表
     *
     * @param listReqVO 查询账簿请求
     * @param response  导出响应
     * @throws IOException IO 异常
     */
    @GetMapping("/subject-balance/export-excel")
    @Operation(summary = "导出科目余额表")
    @PreAuthorize("@ss.hasPermission('fms:ledger:subject-balance:export')")
    @ApiAccessLog(operateType = OperateTypeEnum.EXPORT)
    public void exportSubjectBalance(@Valid FmsLedgerListReqVO listReqVO, HttpServletResponse response) throws IOException {
        ExcelUtils.write(response, "科目余额表.xls", "科目余额表", FmsLedgerSubjectBalanceRespVO.class,
                flattenSubjectBalanceList(ledgerService.getSubjectBalanceList(listReqVO, getLoginUserId())));
    }

    /**
     * 获取多栏账
     *
     * @param listReqVO 查询账簿请求
     * @return 账簿详情
     */
    @GetMapping("/multi-column/list")
    @Operation(summary = "获取多栏账")
    @PreAuthorize("@ss.hasPermission('fms:ledger:multi-column:query')")
    public CommonResult<FmsLedgerMultiColumnRespVO> getMultiColumn(@Valid FmsLedgerListReqVO listReqVO) {
        return success(ledgerService.getMultiColumn(listReqVO, getLoginUserId()));
    }

    /**
     * 导出多栏账
     *
     * @param listReqVO 查询账簿请求
     * @param response  响应
     * @throws IOException IO 异常
     */
    @GetMapping("/multi-column/export-excel")
    @Operation(summary = "导出多栏账")
    @PreAuthorize("@ss.hasPermission('fms:ledger:multi-column:export')")
    @ApiAccessLog(operateType = OperateTypeEnum.EXPORT)
    public void exportMultiColumn(@Valid FmsLedgerListReqVO listReqVO, HttpServletResponse response) throws IOException {
        FmsLedgerMultiColumnRespVO result = ledgerService.getMultiColumn(listReqVO, getLoginUserId());
        ExcelUtils.write(response, "多栏账.xls", "多栏账",
                FmsLedgerMultiColumnExcelHelper.buildHead(result), FmsLedgerMultiColumnExcelHelper.buildData(result));
    }

    /**
     * 获取核算项目明细账
     *
     * @param listReqVO 查询账簿请求
     * @return 账簿列表
     */
    @GetMapping("/auxiliary-detail/list")
    @Operation(summary = "获取核算项目明细账")
    @PreAuthorize("@ss.hasPermission('fms:ledger:detail:query')")
    public CommonResult<List<FmsLedgerAuxiliaryDetailRespVO>> getAuxiliaryDetailList(@Valid FmsLedgerAuxiliaryListReqVO listReqVO) {
        return success(ledgerService.getAuxiliaryDetailList(listReqVO, getLoginUserId()));
    }

    /**
     * 导出核算项目明细账
     *
     * @param listReqVO 查询账簿请求
     * @param response  响应
     * @throws IOException IO 异常
     */
    @GetMapping("/auxiliary-detail/export-excel")
    @Operation(summary = "导出核算项目明细账")
    @PreAuthorize("@ss.hasPermission('fms:ledger:detail:export')")
    @ApiAccessLog(operateType = OperateTypeEnum.EXPORT)
    public void exportAuxiliaryDetail(@Valid FmsLedgerAuxiliaryListReqVO listReqVO, HttpServletResponse response) throws IOException {
        ExcelUtils.write(response, "核算项目明细账.xls", "核算项目明细账",
                FmsLedgerAuxiliaryDetailRespVO.class, ledgerService.getAuxiliaryDetailList(listReqVO, getLoginUserId()));
    }

    /**
     * 获取核算项目余额表
     *
     * @param listReqVO 查询账簿请求
     * @return 账簿列表
     */
    @GetMapping("/auxiliary-balance/list")
    @Operation(summary = "获取核算项目余额表")
    @PreAuthorize("@ss.hasPermission('fms:ledger:subject-balance:query')")
    public CommonResult<List<FmsLedgerAuxiliaryBalanceRespVO>> getAuxiliaryBalanceList(@Valid FmsLedgerAuxiliaryListReqVO listReqVO) {
        return success(ledgerService.getAuxiliaryBalanceList(listReqVO, getLoginUserId()));
    }

    /**
     * 导出核算项目余额表
     *
     * @param listReqVO 查询账簿请求
     * @param response  导出响应
     * @throws IOException IO 异常
     */
    @GetMapping("/auxiliary-balance/export-excel")
    @Operation(summary = "导出核算项目余额表")
    @PreAuthorize("@ss.hasPermission('fms:ledger:subject-balance:export')")
    @ApiAccessLog(operateType = OperateTypeEnum.EXPORT)
    public void exportAuxiliaryBalance(@Valid FmsLedgerAuxiliaryListReqVO listReqVO, HttpServletResponse response) throws IOException {
        ExcelUtils.write(response, "核算项目余额表.xls", "核算项目余额表",
                FmsLedgerAuxiliaryBalanceRespVO.class, ledgerService.getAuxiliaryBalanceList(listReqVO, getLoginUserId()));
    }

    /**
     * 获取数量金额明细账
     *
     * @param listReqVO 查询账簿请求
     * @return 账簿列表
     */
    @GetMapping("/quantity-detail/list")
    @Operation(summary = "获取数量金额明细账")
    @PreAuthorize("@ss.hasPermission('fms:ledger:detail:query')")
    public CommonResult<List<FmsLedgerQuantityDetailRespVO>> getQuantityDetailList(@Valid FmsLedgerListReqVO listReqVO) {
        return success(ledgerService.getQuantityDetailList(listReqVO, getLoginUserId()));
    }

    /**
     * 导出数量金额明细账
     *
     * @param listReqVO 查询账簿请求
     * @param response  导出响应
     * @throws IOException IO 异常
     */
    @GetMapping("/quantity-detail/export-excel")
    @Operation(summary = "导出数量金额明细账")
    @PreAuthorize("@ss.hasPermission('fms:ledger:detail:export')")
    @ApiAccessLog(operateType = OperateTypeEnum.EXPORT)
    public void exportQuantityDetail(@Valid FmsLedgerListReqVO listReqVO, HttpServletResponse response) throws IOException {
        ExcelUtils.write(response, "数量金额明细账.xls", "数量金额明细账",
                FmsLedgerQuantityDetailRespVO.class, ledgerService.getQuantityDetailList(listReqVO, getLoginUserId()));
    }

    /**
     * 获取数量金额总账
     *
     * @param listReqVO 查询账簿请求
     * @return 账簿列表
     */
    @GetMapping("/quantity-general/list")
    @Operation(summary = "获取数量金额总账")
    @PreAuthorize("@ss.hasPermission('fms:ledger:general:query')")
    public CommonResult<List<FmsLedgerQuantityGeneralRespVO>> getQuantityGeneralList(@Valid FmsLedgerListReqVO listReqVO) {
        return success(ledgerService.getQuantityGeneralList(listReqVO, getLoginUserId()));
    }

    /**
     * 导出数量金额总账
     *
     * @param listReqVO 查询账簿请求
     * @param response  响应
     * @throws IOException IO 异常
     */
    @GetMapping("/quantity-general/export-excel")
    @Operation(summary = "导出数量金额总账")
    @PreAuthorize("@ss.hasPermission('fms:ledger:general:export')")
    @ApiAccessLog(operateType = OperateTypeEnum.EXPORT)
    public void exportQuantityGeneral(@Valid FmsLedgerListReqVO listReqVO, HttpServletResponse response) throws IOException {
        ExcelUtils.write(response, "数量金额总账.xls", "数量金额总账", FmsLedgerQuantityGeneralRespVO.class,
                flattenQuantityGeneralList(ledgerService.getQuantityGeneralList(listReqVO, getLoginUserId())));
    }

    private static List<FmsLedgerSubjectBalanceRespVO> flattenSubjectBalanceList(List<FmsLedgerSubjectBalanceRespVO> list) {
        List<FmsLedgerSubjectBalanceRespVO> result = new ArrayList<>();
        list.forEach(item -> {
            result.add(item);
            result.addAll(flattenSubjectBalanceList(item.getChildren()));
        });
        return result;
    }

    private static List<FmsLedgerQuantityGeneralRespVO> flattenQuantityGeneralList(List<FmsLedgerQuantityGeneralRespVO> list) {
        List<FmsLedgerQuantityGeneralRespVO> result = new ArrayList<>();
        list.forEach(item -> {
            if (Boolean.TRUE.equals(item.getQuantityAccounting()) || CollUtil.isNotEmpty(item.getChildren())) {
                result.add(item);
            }
            result.addAll(flattenQuantityGeneralList(item.getChildren()));
        });
        return result;
    }
}
