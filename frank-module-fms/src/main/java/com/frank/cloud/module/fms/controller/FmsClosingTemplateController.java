package com.frank.cloud.module.fms.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.module.fms.entity.vo.FmsClosingTemplateRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsClosingTemplateSaveReqVO;
import com.frank.cloud.module.fms.service.FmsClosingTemplateService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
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

@Tag(name = "管理后台 - FMS 结账模板")
@RestController
@RequestMapping("/fms/closing/template")
@Validated
public class FmsClosingTemplateController {

    @Resource
    private FmsClosingTemplateService closingTemplateService;

    /**
     * 获取结账模板列表
     *
     * @param accountSetId 账套 Id
     * @return 结账模板列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取结账模板列表")
    @Parameter(name = "accountSetId", description = "账套 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('fms:closing:query')")
    public CommonResult<List<FmsClosingTemplateRespVO>> getClosingTemplateList(@RequestParam("accountSetId") @NotNull Long accountSetId) {
        return success(closingTemplateService.getClosingTemplateList(accountSetId, getLoginUserId()));
    }

    /**
     * 创建结账模板
     *
     * @param createReqVO 创建结账模板请求
     * @return 结账模板 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建结账模板")
    @PreAuthorize("@ss.hasPermission('fms:closing:update')")
    public CommonResult<Long> createClosingTemplate(@Valid @RequestBody FmsClosingTemplateSaveReqVO createReqVO) {
        return success(closingTemplateService.createClosingTemplate(createReqVO, getLoginUserId()));
    }

    /**
     * 更新结账模板
     *
     * @param updateReqVO 更新结账模板请求
     * @return 更新是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新结账模板")
    @PreAuthorize("@ss.hasPermission('fms:closing:update')")
    public CommonResult<Boolean> updateClosingTemplate(@Valid @RequestBody FmsClosingTemplateSaveReqVO updateReqVO) {
        closingTemplateService.updateClosingTemplate(updateReqVO, getLoginUserId());
        return success(true);
    }

    /**
     * 删除结账模板
     *
     * @param accountSetId 账套 Id
     * @param id           结账模板 Id
     * @return 删除是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除结账模板")
    @Parameters({
            @Parameter(name = "accountSetId", description = "账套 Id", required = true, example = "1024"),
            @Parameter(name = "id", description = "结账模板 Id", required = true, example = "1024")
    })
    @PreAuthorize("@ss.hasPermission('fms:closing:update')")
    public CommonResult<Boolean> deleteClosingTemplate(@RequestParam("accountSetId") @NotNull Long accountSetId, @RequestParam("id") @NotNull Long id) {
        closingTemplateService.deleteClosingTemplate(accountSetId, id, getLoginUserId());
        return success(true);
    }
}
