package com.frank.cloud.module.fms.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.module.fms.entity.vo.FmsClosingQueryReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsClosingSchemeRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsClosingSchemeSaveReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsProfitLossSettingsSaveReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsSpecialClosingSettingsSaveReqVO;
import com.frank.cloud.module.fms.service.FmsClosingSchemeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.util.List;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - FMS 结账方案")
@RestController
@RequestMapping("/fms/closing/scheme")
@Validated
public class FmsClosingSchemeController {

    @Resource
    private FmsClosingSchemeService closingSchemeService;

    /**
     * 获取结账方案列表
     *
     * @param queryReqVO 查询请求
     * @return 结账方案列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取结账方案列表")
    @PreAuthorize("@ss.hasPermission('fms:closing:query')")
    public CommonResult<List<FmsClosingSchemeRespVO>> getClosingSchemeList(@Valid FmsClosingQueryReqVO queryReqVO) {
        return success(closingSchemeService.getClosingSchemeList(queryReqVO, getLoginUserId()));
    }

    /**
     * 创建结账方案
     *
     * @param createReqVO 创建结账方案请求
     * @return 结账方案 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建结账方案")
    @PreAuthorize("@ss.hasPermission('fms:closing:update')")
    public CommonResult<Long> createClosingScheme(@Valid @RequestBody FmsClosingSchemeSaveReqVO createReqVO) {
        return success(closingSchemeService.createClosingScheme(createReqVO, getLoginUserId()));
    }

    /**
     * 修改结账方案
     *
     * @param updateReqVO 更新结账方案请求
     * @return 修改是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "修改结账方案")
    @PreAuthorize("@ss.hasPermission('fms:closing:update')")
    public CommonResult<Boolean> updateClosingScheme(@Valid @RequestBody FmsClosingSchemeSaveReqVO updateReqVO) {
        closingSchemeService.updateClosingScheme(updateReqVO, getLoginUserId());
        return success(true);
    }

    /**
     * 保存结转损益设置
     *
     * @param saveReqVO 保存结账方案请求
     * @return 结账方案 Id
     */
    @PutMapping("/update-profit-loss-settings")
    @Operation(summary = "保存结转损益设置")
    @PreAuthorize("@ss.hasPermission('fms:closing:update')")
    public CommonResult<Long> saveProfitLossSettings(@Valid @RequestBody FmsProfitLossSettingsSaveReqVO saveReqVO) {
        return success(closingSchemeService.saveProfitLossSettings(saveReqVO, getLoginUserId()));
    }

    /**
     * 保存专用结转设置
     *
     * @param updateReqVO 更新结账方案请求
     * @return 保存是否成功
     */
    @PutMapping("/update-special-settings")
    @Operation(summary = "保存专用结转设置")
    @PreAuthorize("@ss.hasPermission('fms:closing:update')")
    public CommonResult<Boolean> updateSpecialClosingSettings(@Valid @RequestBody FmsSpecialClosingSettingsSaveReqVO updateReqVO) {
        closingSchemeService.updateSpecialClosingSettings(updateReqVO, getLoginUserId());
        return success(true);
    }

    /**
     * 删除结账方案
     *
     * @param accountSetId 账套 Id
     * @param id           结账方案 Id
     * @return 删除是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除结账方案")
    @PreAuthorize("@ss.hasPermission('fms:closing:update')")
    public CommonResult<Boolean> deleteClosingScheme(@RequestParam("accountSetId") @NotNull Long accountSetId, @RequestParam("id") @NotNull Long id) {
        closingSchemeService.deleteClosingScheme(accountSetId, id, getLoginUserId());
        return success(true);
    }
}
