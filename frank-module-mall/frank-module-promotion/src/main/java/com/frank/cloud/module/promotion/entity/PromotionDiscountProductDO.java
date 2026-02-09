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

@Data
@ToString
@Accessors(chain = true)
@TableName("promotion_discount_product")
@EqualsAndHashCode(callSuper = true)
public class PromotionDiscountProductDO extends BaseDO {

    /**
     * Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 活动 Id
     */
    @TableField("activity_id")
    private Long activityId;

    /**
     * 商品 SPU  Id
     */
    @TableField("spu_id")
    private Long spuId;

    /**
     * 商品 SKU Id
     */
    @TableField("sku_id")
    private Long skuId;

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
     * 活动标题
     * 冗余 {@link PromotionDiscountActivityDO#getName()}
     */
    private String activityName;

    /**
     * 秒杀商品状态
     */
    @TableField("activity_status")
    private Integer activityStatus;

    /**
     * 活动开始时间点
     */
    @TableField("activity_start_time")
    private LocalDateTime activityStartTime;

    /**
     * 活动结束时间点
     */
    @TableField("activity_end_time")
    private LocalDateTime activityEndTime;
}
