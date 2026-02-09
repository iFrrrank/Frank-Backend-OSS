package com.frank.cloud.module.promotion.controller;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.PromotionDiscountActivityDO;
import com.frank.cloud.module.promotion.entity.PromotionDiscountProductDO;
import com.frank.cloud.module.promotion.entity.convert.PromotionDiscountActivityConvert;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiscountActivityCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiscountActivityPageReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiscountActivityRespVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiscountActivityUpdateReqVO;
import com.frank.cloud.module.promotion.service.PromotionDiscountActivityService;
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
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;

@Tag(name = "管理后台 - 限时折扣活动")
@RestController
@RequestMapping("/promotion/discount-activity")
@Validated
public class PromotionDiscountActivityController {

    @Resource
    private PromotionDiscountActivityService discountActivityService;

    /**
     * 创建限时折扣活动
     *
     * @param createReqVO 创建限时折扣活动请求
     * @return 限时折扣活动 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建限时折扣活动")
    @PreAuthorize("@ss.hasPermission('promotion:discount-activity:create')")
    public CommonResult<Long> createDiscountActivity(@Valid @RequestBody PromotionDiscountActivityCreateReqVO createReqVO) {
        return success(discountActivityService.createDiscountActivity(createReqVO));
    }

    /**
     * 更新限时折扣活动
     *
     * @param updateReqVO 更新限时折扣活动请求
     * @return 更新限时折扣活动是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新限时折扣活动")
    @PreAuthorize("@ss.hasPermission('promotion:discount-activity:update')")
    public CommonResult<Boolean> updateDiscountActivity(@Valid @RequestBody PromotionDiscountActivityUpdateReqVO updateReqVO) {
        discountActivityService.updateDiscountActivity(updateReqVO);
        return success(true);
    }

    /**
     * 关闭限时折扣活动
     *
     * @param id 限时折扣活动 Id
     * @return 关闭限时折扣活动是否成功
     */
    @PutMapping("/close")
    @Operation(summary = "关闭限时折扣活动")
    @Parameter(name = "id", description = "限时折扣活动 Id", required = true)
    @PreAuthorize("@ss.hasPermission('promotion:discount-activity:close')")
    public CommonResult<Boolean> closeRewardActivity(@RequestParam("id") Long id) {
        discountActivityService.closeDiscountActivity(id);
        return success(true);
    }

    /**
     * 删除限时折扣活动
     *
     * @param id 限时折扣活动 Id
     * @return 删除限时折扣活动是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除限时折扣活动")
    @Parameter(name = "id", description = "限时折扣活动 Id", required = true)
    @PreAuthorize("@ss.hasPermission('promotion:discount-activity:delete')")
    public CommonResult<Boolean> deleteDiscountActivity(@RequestParam("id") Long id) {
        discountActivityService.deleteDiscountActivity(id);
        return success(true);
    }

    /**
     * 获取限时折扣活动
     *
     * @param id 限时折扣活动 Id
     * @return 限时折扣活动
     */
    @GetMapping("/get")
    @Operation(summary = "获取限时折扣活动")
    @Parameter(name = "id", description = "限时折扣活动 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('promotion:discount-activity:query')")
    public CommonResult<PromotionDiscountActivityRespVO> getDiscountActivity(@RequestParam("id") Long id) {
        PromotionDiscountActivityDO discountActivity = discountActivityService.getDiscountActivity(id);
        if (discountActivity == null) {
            return success(null);
        }
        // 拼接结果
        List<PromotionDiscountProductDO> discountProducts = discountActivityService.getDiscountProductsByActivityId(id);
        return success(PromotionDiscountActivityConvert.INSTANCE.convert(discountActivity, discountProducts));
    }

    /**
     * 获取限时折扣活动分页列表
     *
     * @param pageVO 限时折扣活动分页请求
     * @return 限时折扣活动分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取限时折扣活动分页列表")
    @PreAuthorize("@ss.hasPermission('promotion:discount-activity:query')")
    public CommonResult<PageResult<PromotionDiscountActivityRespVO>> getDiscountActivityPage(@Valid PromotionDiscountActivityPageReqVO pageVO) {
        PageResult<PromotionDiscountActivityDO> pageResult = discountActivityService.getDiscountActivityPage(pageVO);
        if (CollUtil.isEmpty(pageResult.getList())) {
            return success(PageResult.empty(pageResult.getTotal()));
        }

        // 拼接数据
        List<PromotionDiscountProductDO> products = discountActivityService.getDiscountProductsByActivityId(convertSet(pageResult.getList(), PromotionDiscountActivityDO::getId));
        return success(PromotionDiscountActivityConvert.INSTANCE.convertPage(pageResult, products));
    }
}
