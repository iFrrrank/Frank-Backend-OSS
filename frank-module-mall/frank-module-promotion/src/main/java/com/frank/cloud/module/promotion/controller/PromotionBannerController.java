package com.frank.cloud.module.promotion.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.PromotionBannerDO;
import com.frank.cloud.module.promotion.entity.convert.PromotionBannerConvert;
import com.frank.cloud.module.promotion.entity.vo.PromotionBannerCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionBannerPageReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionBannerRespVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionBannerUpdateReqVO;
import com.frank.cloud.module.promotion.service.PromotionBannerService;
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

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - Banner 管理")
@RestController
@RequestMapping("/promotion/banner")
@Validated
public class PromotionBannerController {

    @Resource
    private PromotionBannerService bannerService;

    /**
     * 创建 Banner
     *
     * @param createReqVO 创建 Banner 请求
     * @return Banner Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建 Banner")
    @PreAuthorize("@ss.hasPermission('promotion:banner:create')")
    public CommonResult<Long> createBanner(@Valid @RequestBody PromotionBannerCreateReqVO createReqVO) {
        return success(bannerService.createBanner(createReqVO));
    }

    /**
     * 更新 Banner
     *
     * @param updateReqVO 更新 Banner 请求
     * @return 更新 Banner 是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新 Banner")
    @PreAuthorize("@ss.hasPermission('promotion:banner:update')")
    public CommonResult<Boolean> updateBanner(@Valid @RequestBody PromotionBannerUpdateReqVO updateReqVO) {
        bannerService.updateBanner(updateReqVO);
        return success(true);
    }

    /**
     * 删除 Banner
     *
     * @param id Banner Id
     * @return 删除 Banner 是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除 Banner")
    @Parameter(name = "id", description = "Banner Id", required = true)
    @PreAuthorize("@ss.hasPermission('promotion:banner:delete')")
    public CommonResult<Boolean> deleteBanner(@RequestParam("id") Long id) {
        bannerService.deleteBanner(id);
        return success(true);
    }

    /**
     * 获取 Banner
     *
     * @param id Banner Id
     * @return Banner
     */
    @GetMapping("/get")
    @Operation(summary = "获取 Banner")
    @Parameter(name = "id", description = "Banner Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('promotion:banner:query')")
    public CommonResult<PromotionBannerRespVO> getBanner(@RequestParam("id") Long id) {
        PromotionBannerDO banner = bannerService.getBanner(id);
        return success(PromotionBannerConvert.INSTANCE.convert(banner));
    }

    /**
     * 获取 Banner 分页列表
     *
     * @param pageVO Banner 分页请求
     * @return Banner 分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取 Banner 分页列表")
    @PreAuthorize("@ss.hasPermission('promotion:banner:query')")
    public CommonResult<PageResult<PromotionBannerRespVO>> getBannerPage(@Valid PromotionBannerPageReqVO pageVO) {
        PageResult<PromotionBannerDO> pageResult = bannerService.getBannerPage(pageVO);
        return success(PromotionBannerConvert.INSTANCE.convertPage(pageResult));
    }
}
