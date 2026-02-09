package com.frank.cloud.module.promotion.controller;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.collection.MapUtils;
import com.frank.cloud.module.api.MemberUserApi;
import com.frank.cloud.module.api.dto.MemberUserRespDTO;
import com.frank.cloud.module.promotion.entity.PromotionCouponDO;
import com.frank.cloud.module.promotion.entity.convert.PromotionCouponConvert;
import com.frank.cloud.module.promotion.entity.vo.PromotionCouponPageItemRespVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionCouponPageReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionCouponSendReqVO;
import com.frank.cloud.module.promotion.service.PromotionCouponService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.Map;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;

@Tag(name = "管理后台 - 优惠劵")
@RestController
@RequestMapping("/promotion/coupon")
@Validated
public class PromotionCouponController {

    @Resource
    private PromotionCouponService couponService;

    @Resource
    private MemberUserApi memberUserApi;

    /**
     * 删除优惠劵
     *
     * @param id 优惠劵 Id
     * @return 删除优惠劵是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除优惠劵")
    @Parameter(name = "id", description = "优惠劵 Id", required = true)
    @PreAuthorize("@ss.hasPermission('promotion:coupon:delete')")
    public CommonResult<Boolean> deleteCoupon(@RequestParam("id") Long id) {
        couponService.deleteCoupon(id);
        return success(true);
    }

    /**
     * 获取优惠劵分页列表
     *
     * @param pageVO 优惠劵分页请求
     * @return 优惠劵分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取优惠劵分页列表")
    @PreAuthorize("@ss.hasPermission('promotion:coupon:query')")
    public CommonResult<PageResult<PromotionCouponPageItemRespVO>> getCouponPage(@Valid PromotionCouponPageReqVO pageVO) {
        PageResult<PromotionCouponDO> pageResult = couponService.getCouponPage(pageVO);
        PageResult<PromotionCouponPageItemRespVO> pageResulVO = PromotionCouponConvert.INSTANCE.convertPage(pageResult);
        if (CollUtil.isEmpty(pageResulVO.getList())) {
            return success(pageResulVO);
        }

        // 读取用户信息，进行拼接
        Map<Long, MemberUserRespDTO> userMap = memberUserApi.getUserMap(convertSet(pageResult.getList(), PromotionCouponDO::getUserId));
        pageResulVO.getList().forEach(itemRespVO -> MapUtils.findAndThen(userMap, itemRespVO.getUserId(),
                userRespDTO -> itemRespVO.setNickname(userRespDTO.getNickname())));
        return success(pageResulVO);
    }

    /**
     * 发送优惠劵
     *
     * @param reqVO 发送优惠劵请求
     * @return 发送优惠劵是否成功
     */
    @PostMapping("/send")
    @Operation(summary = "发送优惠劵")
    @PreAuthorize("@ss.hasPermission('promotion:coupon:send')")
    public CommonResult<Boolean> sendCoupon(@Valid @RequestBody PromotionCouponSendReqVO reqVO) {
        couponService.takeCouponByAdmin(reqVO.getTemplateId(), reqVO.getUserIds());
        return success(true);
    }
}
