package com.frank.cloud.module.promotion.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.PromotionCouponTemplateDO;
import com.frank.cloud.module.promotion.entity.convert.PromotionCouponTemplateConvert;
import com.frank.cloud.module.promotion.entity.vo.PromotionCouponTemplateCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionCouponTemplatePageReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionCouponTemplateRespVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionCouponTemplateUpdateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionCouponTemplateUpdateStatusReqVO;
import com.frank.cloud.module.promotion.service.PromotionCouponTemplateService;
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
import java.util.Collection;
import java.util.List;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 优惠劵模板")
@RestController
@RequestMapping("/promotion/coupon-template")
@Validated
public class PromotionCouponTemplateController {

    @Resource
    private PromotionCouponTemplateService couponTemplateService;

    /**
     * 创建优惠劵模板
     *
     * @param createReqVO 创建优惠劵模板请求
     * @return 优惠劵模板 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建优惠劵模板")
    @PreAuthorize("@ss.hasPermission('promotion:coupon-template:create')")
    public CommonResult<Long> createCouponTemplate(@Valid @RequestBody PromotionCouponTemplateCreateReqVO createReqVO) {
        return success(couponTemplateService.createCouponTemplate(createReqVO));
    }

    /**
     * 更新优惠劵模板
     *
     * @param updateReqVO 更新优惠劵模板请求
     * @return 更新优惠劵模板是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新优惠劵模板")
    @PreAuthorize("@ss.hasPermission('promotion:coupon-template:update')")
    public CommonResult<Boolean> updateCouponTemplate(@Valid @RequestBody PromotionCouponTemplateUpdateReqVO updateReqVO) {
        couponTemplateService.updateCouponTemplate(updateReqVO);
        return success(true);
    }

    /**
     * 更新优惠劵模板状态
     *
     * @param reqVO 更新优惠劵模板状态请求
     * @return 更新优惠劵模板状态是否成功
     */
    @PutMapping("/update-status")
    @Operation(summary = "更新优惠劵模板状态")
    @PreAuthorize("@ss.hasPermission('promotion:coupon-template:update')")
    public CommonResult<Boolean> updateCouponTemplateStatus(@Valid @RequestBody PromotionCouponTemplateUpdateStatusReqVO reqVO) {
        couponTemplateService.updateCouponTemplateStatus(reqVO.getId(), reqVO.getStatus());
        return success(true);
    }

    /**
     * 删除优惠劵模板
     *
     * @param id 优惠劵模板 Id
     * @return 删除优惠劵模板是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除优惠劵模板")
    @Parameter(name = "id", description = "优惠劵模板 Id", required = true)
    @PreAuthorize("@ss.hasPermission('promotion:coupon-template:delete')")
    public CommonResult<Boolean> deleteCouponTemplate(@RequestParam("id") Long id) {
        couponTemplateService.deleteCouponTemplate(id);
        return success(true);
    }

    /**
     * 获取优惠劵模板
     *
     * @param id 优惠劵模板 Id
     * @return 优惠劵模板
     */
    @GetMapping("/get")
    @Operation(summary = "获取优惠劵模板")
    @Parameter(name = "id", description = "优惠劵模板 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('promotion:coupon-template:query')")
    public CommonResult<PromotionCouponTemplateRespVO> getCouponTemplate(@RequestParam("id") Long id) {
        PromotionCouponTemplateDO couponTemplate = couponTemplateService.getCouponTemplate(id);
        return success(PromotionCouponTemplateConvert.INSTANCE.convert(couponTemplate));
    }

    /**
     * 获取优惠劵模板分页列表
     *
     * @param pageVO 优惠劵模板分页请求
     * @return 优惠劵模板分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取优惠劵模板分页列表")
    @PreAuthorize("@ss.hasPermission('promotion:coupon-template:query')")
    public CommonResult<PageResult<PromotionCouponTemplateRespVO>> getCouponTemplatePage(@Valid PromotionCouponTemplatePageReqVO pageVO) {
        PageResult<PromotionCouponTemplateDO> pageResult = couponTemplateService.getCouponTemplatePage(pageVO);
        return success(PromotionCouponTemplateConvert.INSTANCE.convertPage(pageResult));
    }

    /**
     * 获取优惠劵模板列表
     *
     * @param ids 优惠劵模板 Ids
     * @return 优惠劵模板列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取优惠劵模板列表")
    @Parameter(name = "ids", description = "优惠劵模板 Ids", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('promotion:coupon-template:query')")
    public CommonResult<List<PromotionCouponTemplateRespVO>> getCouponTemplateList(@RequestParam("ids") Collection<Long> ids) {
        List<PromotionCouponTemplateDO> list = couponTemplateService.getCouponTemplateList(ids);
        return success(PromotionCouponTemplateConvert.INSTANCE.convertList(list));
    }
}
