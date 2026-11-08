package com.frank.cloud.module.fms.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.module.fms.entity.vo.FmsClosingSchemeGenerateReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsClosingVoucherGenerateReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsProfitLossGenerateReqVO;
import com.frank.cloud.module.fms.service.FmsClosingVoucherService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - FMS 结转凭证")
@RestController
@RequestMapping("/fms/closing/voucher")
@Validated
public class FmsClosingVoucherController {

    @Resource
    private FmsClosingVoucherService closingVoucherService;

    /**
     * 生成结转损益凭证
     *
     * @param generateReqVO 生成结转损益凭证请求
     * @return 结账凭证 Id
     */
    @PostMapping("/generate-profit-loss")
    @Operation(summary = "生成结转损益凭证")
    @PreAuthorize("@ss.hasPermission('fms:closing:profit-loss')")
    public CommonResult<Long> generateProfitLossVoucher(@Valid @RequestBody FmsProfitLossGenerateReqVO generateReqVO) {
        return success(closingVoucherService.generateProfitLossVoucher(generateReqVO, getLoginUserId()));
    }

    /**
     * 生成结账方案凭证
     *
     * @param generateReqVO 生成结账方案凭证请求
     * @return 结账凭证 Id
     */
    @PostMapping("/generate-scheme")
    @Operation(summary = "生成结账方案凭证")
    @PreAuthorize("@ss.hasPermission('fms:closing:profit-loss')")
    public CommonResult<Long> generateClosingSchemeVoucher(@Valid @RequestBody FmsClosingSchemeGenerateReqVO generateReqVO) {
        return success(closingVoucherService.generateClosingSchemeVoucher(generateReqVO, getLoginUserId()));
    }

    /**
     * 批量生成结转凭证
     *
     * @param generateReqVO 批量生成结转凭证请求
     * @return 结账凭证列表
     */
    @PostMapping("/generate-list")
    @Operation(summary = "批量生成结转凭证")
    @PreAuthorize("@ss.hasPermission('fms:closing:profit-loss')")
    public CommonResult<List<Long>> generateClosingVoucherList(@Valid @RequestBody FmsClosingVoucherGenerateReqVO generateReqVO) {
        return success(closingVoucherService.generateClosingVoucherList(generateReqVO, getLoginUserId()));
    }
}
