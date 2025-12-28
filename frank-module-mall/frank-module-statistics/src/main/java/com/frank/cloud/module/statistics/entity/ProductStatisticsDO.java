package com.frank.cloud.module.statistics.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.time.LocalDate;

@Data
@ToString
@Accessors(chain = true)
@TableName("product_statistics")
@EqualsAndHashCode(callSuper = true)
public class ProductStatisticsDO extends BaseDO {

    /**
     * Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 统计日期
     */
    @TableField("time")
    private LocalDate time;

    /**
     * 商品 SPU Id
     */
    @TableField("spu_id")
    private Long spuId;

    /**
     * 浏览量
     */
    @TableField("browse_count")
    private Integer browseCount;

    /**
     * 访客量
     */
    @TableField("browse_user_count")
    private Integer browseUserCount;

    /**
     * 收藏数量
     */
    @TableField("favorite_count")
    private Integer favoriteCount;

    /**
     * 加购数量
     */
    @TableField("cart_count")
    private Integer cartCount;

    /**
     * 下单件数
     */
    @TableField("order_count")
    private Integer orderCount;

    /**
     * 支付件数
     */
    @TableField("order_pay_count")
    private Integer orderPayCount;

    /**
     * 支付金额，单位：分
     */
    @TableField("order_pay_price")
    private Integer orderPayPrice;

    /**
     * 退款件数
     */
    @TableField("after_sale_count")
    private Integer afterSaleCount;

    /**
     * 退款金额，单位：分
     */
    @TableField("after_sale_refund_price")
    private Integer afterSaleRefundPrice;

    /**
     * 访客支付转化率（百分比）
     */
    @TableField("browse_convert_percent")
    private Integer browseConvertPercent;
}
