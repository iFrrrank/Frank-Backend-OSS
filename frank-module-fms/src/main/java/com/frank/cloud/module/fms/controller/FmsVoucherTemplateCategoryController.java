package com.frank.cloud.module.fms.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.fms.entity.FmsVoucherTemplateCategoryDO;
import com.frank.cloud.module.fms.entity.vo.FmsVoucherTemplateCategoryRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsVoucherTemplateCategorySaveReqVO;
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

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - FMS 凭证模板分类")
@RestController
@RequestMapping("/fms/config/voucher-template-category")
@Validated
public class FmsVoucherTemplateCategoryController {

    @Resource
    private FmsVoucherTemplateService voucherTemplateService;

    @Resource
    private FmsAccountSetService accountSetService;

    /**
     * 创建凭证模板分类
     *
     * @param createReqVO 创建凭证模板分类请求
     * @return 凭证模板分类 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建凭证模板分类")
    @PreAuthorize("@ss.hasPermission('fms:config:voucher-template-category:create')")
    public CommonResult<Long> createTemplateCategory(@Valid @RequestBody FmsVoucherTemplateCategorySaveReqVO createReqVO) {
        return success(voucherTemplateService.createTemplateCategory(createReqVO, getLoginUserId()));
    }

    /**
     * 修改凭证模板分类
     *
     * @param updateReqVO 更新凭证模板分类请求
     * @return 修改是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "修改凭证模板分类")
    @PreAuthorize("@ss.hasPermission('fms:config:voucher-template-category:update')")
    public CommonResult<Boolean> updateTemplateCategory(@Valid @RequestBody FmsVoucherTemplateCategorySaveReqVO updateReqVO) {
        voucherTemplateService.updateTemplateCategory(updateReqVO, getLoginUserId());
        return success(true);
    }

    /**
     * 删除凭证模板分类
     *
     * @param accountSetId 账套 Id
     * @param id           凭证模板分类 Id
     * @return 删除是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除凭证模板分类")
    @PreAuthorize("@ss.hasPermission('fms:config:voucher-template-category:delete')")
    public CommonResult<Boolean> deleteTemplateCategory(@RequestParam("accountSetId") @NotNull Long accountSetId, @RequestParam("id") @NotNull Long id) {
        voucherTemplateService.deleteTemplateCategory(accountSetId, id, getLoginUserId());
        return success(true);
    }

    /**
     * 获取凭证模板分类列表
     *
     * @param accountSetId 账套 Id
     * @return 凭证模板分类列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取凭证模板分类列表")
    @PreAuthorize("@ss.hasPermission('fms:config:voucher-template-category:query')")
    public CommonResult<List<FmsVoucherTemplateCategoryRespVO>> getTemplateCategoryList(@RequestParam("accountSetId") @NotNull Long accountSetId) {
        accountSetService.validateAccountSetReadPermission(accountSetId, getLoginUserId());
        List<FmsVoucherTemplateCategoryDO> categories = voucherTemplateService.getTemplateCategoryList(accountSetId);
        return success(BeanUtils.toBean(categories, FmsVoucherTemplateCategoryRespVO.class));
    }

    /**
     * 获取凭证模板分类精简列表
     *
     * @param accountSetId 账套 Id
     * @return 凭证模板分类列表
     */
    @GetMapping("/simple-list")
    @Operation(summary = "获取凭证模板分类精简列表", description = "主要用于前端的下拉选项")
    public CommonResult<List<FmsVoucherTemplateCategoryRespVO>> getTemplateCategorySimpleList(@RequestParam("accountSetId") @NotNull Long accountSetId) {
        accountSetService.validateAccountSetReadPermission(accountSetId, getLoginUserId());
        List<FmsVoucherTemplateCategoryDO> categories = voucherTemplateService.getTemplateCategoryList(accountSetId);
        return success(convertList(categories, category -> new FmsVoucherTemplateCategoryRespVO()
                .setId(category.getId()).setName(category.getName())));
    }
}
