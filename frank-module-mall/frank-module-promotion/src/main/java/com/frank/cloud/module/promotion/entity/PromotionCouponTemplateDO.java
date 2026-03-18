package com.frank.cloud.module.promotion.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;
import java.util.List;

@Data
@ToString
@Accessors(chain = true)
@TableName("promotion_coupon_template")
@EqualsAndHashCode(callSuper = true)
public class PromotionCouponTemplateDO extends BaseDO {

    /**
     * 领取数量 - 不限制
     */
    public static final Integer TAKE_LIMIT_COUNT_MAX = -1;

    /**
     * 发放数量 - 不限制
     */
    public static final Integer TOTAL_COUNT_MAX = -1;

    /**
     * 模板 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 优惠劵名
     */
    @TableField("name")
    private String name;

    /**
     * 状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 发放数量，-1：不限制
     */
    @TableField("total_count")
    private Integer totalCount;

    /**
     * 每人限领个数，-1：则表示不限制
     */
    @TableField("take_limit_count")
    private Integer takeLimitCount;

    /**
     * 领取方式
     */
    @TableField("take_type")
    private Integer takeType;

    /**
     * 是否设置满多少金额可用，单位：分
     */
    @TableField("use_price")
    private Integer usePrice;

    /**
     * 商品范围
     */
    @TableField("product_scope")
    private Integer productScope;

    /**
     * 商品范围 Id的数组
     */
    @TableField("product_scope_values")
    private List<Long> productScopeValues;

    /**
     * 生效日期类型
     */
    @TableField("validity_type")
    private Integer validityType;

    /**
     * 固定日期-生效开始时间
     */
    @TableField("valid_start_time")
    private LocalDateTime validStartTime;

    /**
     * 固定日期-生效结束时间
     */
    @TableField("valid_end_time")
    private LocalDateTime validEndTime;

    /**
     * 领取日期-开始天数
     */
    @TableField("fixed_start_term")
    private Integer fixedStartTerm;

    /**
     * 领取日期-结束天数
     */
    @TableField("fixed_end_term")
    private Integer fixedEndTerm;

    /**
     * 优惠类型，1：代金卷；2：折扣卷
     */
    @TableField("discount_type")
    private Integer discountType;

    /**
     * 折扣百分比
     */
    @TableField("discount_percent")
    private Integer discountPercent;

    /**
     * 优惠金额，单位：分
     */
    @TableField("discount_price")
    private Integer discountPrice;

    /**
     * 折扣上限，仅在 preferentialType 等于 2 时生效。例如，折扣上限为 20 元，当使用 8 折优惠券，订单金额为 1000 元时，最高只可折扣 20 元，而非 80 元。
     */
    @TableField("discount_limit_price")
    private Integer discountLimitPrice;

    /**
     * 领取优惠券的数量
     */
    @TableField("take_count")
    private Integer takeCount;

    /**
     * 使用优惠券的次数
     */
    @TableField("use_count")
    private Integer useCount;
}
