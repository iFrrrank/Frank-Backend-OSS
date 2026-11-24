package com.frank.cloud.module.fms.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.fms.entity.FmsVoucherTemplateCategoryDO;
import com.frank.cloud.module.fms.entity.FmsVoucherTemplateDO;
import com.frank.cloud.module.fms.entity.vo.FmsVoucherTemplateRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsVoucherTemplateSaveReqVO;
import com.frank.cloud.module.fms.service.FmsAccountSetService;
import com.frank.cloud.module.fms.service.FmsVoucherTemplateService;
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
import java.util.Map;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.MapUtils.findAndThen;
import static com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - FMS 凭证模板")
@RestController
@RequestMapping("/fms/config/voucher-template")
@Validated
public class FmsVoucherTemplateController {

    @Resource
    private FmsVoucherTemplateService voucherTemplateService;

    @Resource
    private FmsAccountSetService accountSetService;

    /**
     * 创建凭证模板
     *
     * @param createReqVO 创建凭证模板请求
     * @return 凭证模板 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建凭证模板")
    @PreAuthorize("@ss.hasPermission('fms:config:voucher-template:create')")
    public CommonResult<Long> createVoucherTemplate(@Valid @RequestBody FmsVoucherTemplateSaveReqVO createReqVO) {
        return success(voucherTemplateService.createVoucherTemplate(createReqVO, getLoginUserId()));
    }

    /**
     * 修改凭证模板
     *
     * @param updateReqVO 更新凭证模板请求
     * @return 修改是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "修改凭证模板")
    @PreAuthorize("@ss.hasPermission('fms:config:voucher-template:update')")
    public CommonResult<Boolean> updateVoucherTemplate(@Valid @RequestBody FmsVoucherTemplateSaveReqVO updateReqVO) {
        voucherTemplateService.updateVoucherTemplate(updateReqVO, getLoginUserId());
        return success(true);
    }

    /**
     * 删除凭证模板
     *
     * @param accountSetId 账套 Id
     * @param id           凭证模板 Id
     * @return 删除是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除凭证模板")
    @PreAuthorize("@ss.hasPermission('fms:config:voucher-template:delete')")
    public CommonResult<Boolean> deleteVoucherTemplate(
            @RequestParam("accountSetId") @NotNull Long accountSetId,
            @RequestParam("id") @NotNull Long id) {
        voucherTemplateService.deleteVoucherTemplate(accountSetId, id, getLoginUserId());
        return success(true);
    }

    /**
     * 获取凭证模板列表
     *
     * @param accountSetId 账套 Id
     * @return 凭证模板列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取凭证模板列表")
    @PreAuthorize("@ss.hasPermission('fms:config:voucher-template:query')")
    public CommonResult<List<FmsVoucherTemplateRespVO>> getVoucherTemplateList(@RequestParam("accountSetId") @NotNull Long accountSetId) {
        accountSetService.validateAccountSetReadPermission(accountSetId, getLoginUserId());
        return success(buildVoucherTemplateRespVOList(accountSetId));
    }

    /**
     * 获取凭证模板精简列表
     *
     * @param accountSetId 账套 Id
     * @return 凭证模板列表
     */
    @GetMapping("/simple-list")
    @Operation(summary = "获取凭证模板精简列表", description = "主要用于录凭证时套用凭证模板")
    public CommonResult<List<FmsVoucherTemplateRespVO>> getVoucherTemplateSimpleList(@RequestParam("accountSetId") @NotNull Long accountSetId) {
        accountSetService.validateAccountSetReadPermission(accountSetId, getLoginUserId());
        return success(buildVoucherTemplateRespVOList(accountSetId));
    }

    private List<FmsVoucherTemplateRespVO> buildVoucherTemplateRespVOList(Long accountSetId) {
        Map<Long, FmsVoucherTemplateCategoryDO> categoryMap = voucherTemplateService.getTemplateCategoryMap(accountSetId);
        List<FmsVoucherTemplateDO> templates = voucherTemplateService.getVoucherTemplateList(accountSetId);
        return BeanUtils.toBean(templates, FmsVoucherTemplateRespVO.class, template -> {
            findAndThen(categoryMap, template.getCategoryId(), category -> template.setCategoryName(category.getName()));
        });
    }
}
