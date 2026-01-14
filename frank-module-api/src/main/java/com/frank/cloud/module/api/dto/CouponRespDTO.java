package com.frank.cloud.module.api.dto;

import com.frank.cloud.module.enums.CouponStatusEnum;
import com.frank.cloud.module.enums.CouponTakeTypeEnum;
import com.frank.cloud.module.enums.PromotionDiscountTypeEnum;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 优惠劵 Response DTO
 */
@Data
public class CouponRespDTO {

    /**
     * 优惠劵 Id
     */
    private Long id;

    /**
     * 优惠劵模板 Id
     */
    private Integer templateId;

    /**
     * 优惠劵名称
     */
    private String name;

    /**
     * 优惠劵状态
     * 枚举 {@link CouponStatusEnum}
     */
    private Integer status;

    /**
     * 用户 Id
     * 关联 MemberUserDO 的 id 字段
     */
    private Long userId;

    /**
     * 领取类型
     * 枚举 {@link CouponTakeTypeEnum}
     */
    private Integer takeType;

    /**
     * 是否设置满多少金额可用，单位：分
     */
    private Integer usePrice;

    /**
     * 生效开始时间
     */
    private LocalDateTime validStartTime;

    /**
     * 生效结束时间
     */
    private LocalDateTime validEndTime;

    /**
     * 商品范围
     */
    private Integer productScope;

    /**
     * 商品范围编号的数组
     */
    private List<Long> productScopeValues;

    /**
     * 折扣类型
     */
    private Integer discountType;

    /**
     * 折扣百分比
     */
    private Integer discountPercent;

    /**
     * 优惠金额，单位：分
     */
    private Integer discountPrice;

    /**
     * 折扣上限，仅在 {@link #discountType} 等于 {@link PromotionDiscountTypeEnum#PERCENT} 时生效
     */
    private Integer discountLimitPrice;

    /**
     * 使用订单号
     */
    private Long useOrderId;

    /**
     * 使用时间
     */
    private LocalDateTime useTime;
}
