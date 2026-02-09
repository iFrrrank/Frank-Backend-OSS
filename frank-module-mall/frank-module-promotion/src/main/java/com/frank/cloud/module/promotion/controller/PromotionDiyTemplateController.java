package com.frank.cloud.module.promotion.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.PromotionDiyPageDO;
import com.frank.cloud.module.promotion.entity.PromotionDiyTemplateDO;
import com.frank.cloud.module.promotion.entity.convert.PromotionDiyTemplateConvert;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiyTemplateCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiyTemplatePageReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiyTemplatePropertyRespVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiyTemplatePropertyUpdateRequestVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiyTemplateRespVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiyTemplateUpdateReqVO;
import com.frank.cloud.module.promotion.service.PromotionDiyPageService;
import com.frank.cloud.module.promotion.service.PromotionDiyTemplateService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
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
import java.util.List;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 装修模板")
@RestController
@RequestMapping("/promotion/diy-template")
@Validated
public class PromotionDiyTemplateController {

    @Resource
    private PromotionDiyTemplateService diyTemplateService;

    @Resource
    private PromotionDiyPageService diyPageService;

    /**
     * 创建装修模板
     *
     * @param createReqVO 创建装修模板请求
     * @return 装修模板 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建装修模板")
    @PreAuthorize("@ss.hasPermission('promotion:diy-template:create')")
    public CommonResult<Long> createDiyTemplate(@Valid @RequestBody PromotionDiyTemplateCreateReqVO createReqVO) {
        return success(diyTemplateService.createDiyTemplate(createReqVO));
    }

    /**
     * 更新装修模板
     *
     * @param updateReqVO 更新装修模板请求
     * @return 更新装修模板是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新装修模板")
    @PreAuthorize("@ss.hasPermission('promotion:diy-template:update')")
    public CommonResult<Boolean> updateDiyTemplate(@Valid @RequestBody PromotionDiyTemplateUpdateReqVO updateReqVO) {
        diyTemplateService.updateDiyTemplate(updateReqVO);
        return success(true);
    }

    /**
     * 使用装修模板
     *
     * @param id 装修模板 Id
     * @return 使用装修模板是否成功
     */
    @PutMapping("/use")
    @Operation(summary = "使用装修模板")
    @PreAuthorize("@ss.hasPermission('promotion:diy-template:use')")
    public CommonResult<Boolean> useDiyTemplate(@RequestParam("id") Long id) {
        diyTemplateService.useDiyTemplate(id);
        return success(true);
    }

    /**
     * 删除装修模板
     *
     * @param id 装修模板 Id
     * @return 删除装修模板是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除装修模板")
    @Parameter(name = "id", description = "装修模板 Id", required = true)
    @PreAuthorize("@ss.hasPermission('promotion:diy-template:delete')")
    public CommonResult<Boolean> deleteDiyTemplate(@RequestParam("id") Long id) {
        diyTemplateService.deleteDiyTemplate(id);
        return success(true);
    }

    /**
     * 获取装修模板
     *
     * @param id 装修模板 Id
     * @return 装修模板
     */
    @GetMapping("/get")
    @Operation(summary = "获取装修模板")
    @Parameter(name = "id", description = "装修模板 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('promotion:diy-template:query')")
    public CommonResult<PromotionDiyTemplateRespVO> getDiyTemplate(@RequestParam("id") Long id) {
        PromotionDiyTemplateDO diyTemplate = diyTemplateService.getDiyTemplate(id);
        return success(PromotionDiyTemplateConvert.INSTANCE.convert(diyTemplate));
    }

    /**
     * 获取装修模板分页列表
     *
     * @param pageVO 装修模板分页请求
     * @return 装修模板分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取装修模板分页列表")
    @PreAuthorize("@ss.hasPermission('promotion:diy-template:query')")
    public CommonResult<PageResult<PromotionDiyTemplateRespVO>> getDiyTemplatePage(@Valid PromotionDiyTemplatePageReqVO pageVO) {
        PageResult<PromotionDiyTemplateDO> pageResult = diyTemplateService.getDiyTemplatePage(pageVO);
        return success(PromotionDiyTemplateConvert.INSTANCE.convertPage(pageResult));
    }

    /**
     * 获取装修模板属性
     *
     * @param id 装修模板 Id
     * @return 装修模板属性
     */
    @GetMapping("/get-property")
    @Operation(summary = "获取装修模板属性")
    @Parameter(name = "id", description = "装修模板 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('promotion:diy-template:query')")
    public CommonResult<PromotionDiyTemplatePropertyRespVO> getDiyTemplateProperty(@RequestParam("id") Long id) {
        PromotionDiyTemplateDO diyTemplate = diyTemplateService.getDiyTemplate(id);
        List<PromotionDiyPageDO> pages = diyPageService.getDiyPageByTemplateId(id);
        return success(PromotionDiyTemplateConvert.INSTANCE.convertPropertyVo(diyTemplate, pages));
    }

    /**
     * 更新装修模板属性
     *
     * @param updateReqVO 更新装修模板属性请求
     * @return 更新装修模板属性是否成功
     */
    @PutMapping("/update-property")
    @Operation(summary = "更新装修模板属性")
    @PreAuthorize("@ss.hasPermission('promotion:diy-template:update')")
    public CommonResult<Boolean> updateDiyTemplateProperty(@Valid @RequestBody PromotionDiyTemplatePropertyUpdateRequestVO updateReqVO) {
        diyTemplateService.updateDiyTemplateProperty(updateReqVO);
        return success(true);
    }
}
