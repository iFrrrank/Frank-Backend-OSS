package com.frank.cloud.module.promotion.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.DiyPageDO;
import com.frank.cloud.module.promotion.entity.DiyTemplateDO;
import com.frank.cloud.module.promotion.entity.convert.DiyTemplateConvert;
import com.frank.cloud.module.promotion.entity.vo.DiyTemplateCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.DiyTemplatePageReqVO;
import com.frank.cloud.module.promotion.entity.vo.DiyTemplatePropertyRespVO;
import com.frank.cloud.module.promotion.entity.vo.DiyTemplatePropertyUpdateRequestVO;
import com.frank.cloud.module.promotion.entity.vo.DiyTemplateRespVO;
import com.frank.cloud.module.promotion.entity.vo.DiyTemplateUpdateReqVO;
import com.frank.cloud.module.promotion.service.DiyPageService;
import com.frank.cloud.module.promotion.service.DiyTemplateService;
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
public class DiyTemplateController {

    @Resource
    private DiyTemplateService diyTemplateService;

    @Resource
    private DiyPageService diyPageService;

    /**
     * 创建装修模板
     *
     * @param createReqVO 创建装修模板请求
     * @return 装修模板 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建装修模板")
    @PreAuthorize("@ss.hasPermission('promotion:diy-template:create')")
    public CommonResult<Long> createDiyTemplate(@Valid @RequestBody DiyTemplateCreateReqVO createReqVO) {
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
    public CommonResult<Boolean> updateDiyTemplate(@Valid @RequestBody DiyTemplateUpdateReqVO updateReqVO) {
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
    public CommonResult<DiyTemplateRespVO> getDiyTemplate(@RequestParam("id") Long id) {
        DiyTemplateDO diyTemplate = diyTemplateService.getDiyTemplate(id);
        return success(DiyTemplateConvert.INSTANCE.convert(diyTemplate));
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
    public CommonResult<PageResult<DiyTemplateRespVO>> getDiyTemplatePage(@Valid DiyTemplatePageReqVO pageVO) {
        PageResult<DiyTemplateDO> pageResult = diyTemplateService.getDiyTemplatePage(pageVO);
        return success(DiyTemplateConvert.INSTANCE.convertPage(pageResult));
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
    public CommonResult<DiyTemplatePropertyRespVO> getDiyTemplateProperty(@RequestParam("id") Long id) {
        DiyTemplateDO diyTemplate = diyTemplateService.getDiyTemplate(id);
        List<DiyPageDO> pages = diyPageService.getDiyPageByTemplateId(id);
        return success(DiyTemplateConvert.INSTANCE.convertPropertyVo(diyTemplate, pages));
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
    public CommonResult<Boolean> updateDiyTemplateProperty(@Valid @RequestBody DiyTemplatePropertyUpdateRequestVO updateReqVO) {
        diyTemplateService.updateDiyTemplateProperty(updateReqVO);
        return success(true);
    }
}
