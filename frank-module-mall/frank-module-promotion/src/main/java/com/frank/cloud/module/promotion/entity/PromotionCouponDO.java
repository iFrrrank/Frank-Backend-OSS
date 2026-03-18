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
@TableName("promotion_coupon")
@EqualsAndHashCode(callSuper = true)
public class PromotionCouponDO extends BaseDO {

    /**
     * 优惠劵 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 优惠劵模板 Id
     */
    @TableField("template_id")
    private Long templateId;

    /**
     * 优惠劵名
     */
    @TableField("name")
    private String name;

    /**
     * 优惠码状态，1：未使用；2：已使用；3：已失效
     */
    @TableField("status")
    private Integer status;

    /**
     * 用户 Id
     */
    @TableField("user_id")
    private Long userId;

    /**
     * 领取类型，1：用户主动领取；2：后台自动发放
     */
    @TableField("take_type")
    private Integer takeType;

    /**
     * 是否设置满多少金额可用，单位：分
     */
    @TableField("use_price")
    private Integer usePrice;

    /**
     * 生效开始时间
     */
    @TableField("valid_start_time")
    private LocalDateTime validStartTime;

    /**
     * 生效结束时间
     */
    @TableField("valid_end_time")
    private LocalDateTime validEndTime;

    /**
     * 商品范围
     */
    @TableField("product_scope")
    private Integer productScope;

    /**
     * 商品范围 Id 的数组
     */
    @TableField("product_scope_values")
    private List<Long> productScopeValues;

    /**
     * 折扣类型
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
     * 折扣上限
     */
    @TableField("discount_limit_price")
    private Integer discountLimitPrice;

    /**
     * 使用订单号
     */
    @TableField("use_order_id")
    private Long useOrderId;

    /**
     * 使用时间
     */
    @TableField("use_time")
    private LocalDateTime useTime;
}
