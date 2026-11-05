package com.frank.cloud.module.trade.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

@Data
@ToString
@Accessors(chain = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName(value = "trade_order_item", autoResultMap = true)
@EqualsAndHashCode(callSuper = true)
public class TradeOrderItemDO extends BaseDO {

    /**
     * 订单项 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户 Id
     */
    @TableField("user_id")
    private Long userId;

    /**
     * 订单 Id
     */
    @TableField("order_id")
    private Long orderId;

    /**
     * 购物车项 Id
     */
    @TableField("cart_id")
    private Long cartId;

    /**
     * 商品 SPU Id
     */
    @TableField("spu_id")
    private Long spuId;

    /**
     * 商品 SPU 名称
     */
    @TableField("spu_name")
    private String spuName;

    /**
     * 商品 SKU Id
     */
    @TableField("sku_id")
    private Long skuId;

    /**
     * 商品属性数组，JSON 格式
     */
    @TableField(value = "properties", typeHandler = JacksonTypeHandler.class)
    private List<Property> properties;

    /**
     * 商品图片
     */
    @TableField("pic_url")
    private String picUrl;

    /**
     * 购买数量
     */
    @TableField("count")
    private Integer count;

    /**
     * 是否评价
     */
    @TableField("comment_status")
    private Boolean commentStatus;

    /**
     * 商品原价（单），单位：分
     */
    @TableField("price")
    private Integer price;

    /**
     * 商品级优惠（总），单位：分
     */
    @TableField("discount_price")
    private Integer discountPrice;

    /**
     * 运费金额，单位：分
     */
    @TableField("delivery_price")
    private Integer deliveryPrice;

    /**
     * 订单调价（总），单位：分
     */
    @TableField("adjust_price")
    private Integer adjustPrice;

    /**
     * 子订单实付金额（总），不算主订单分摊金额，单位：分
     */
    @TableField("pay_price")
    private Integer payPrice;

    /**
     * 优惠劵减免金额，单位：分
     */
    @TableField("coupon_price")
    private Integer couponPrice;

    /**
     * 积分抵扣的金额
     */
    @TableField("point_price")
    private Integer pointPrice;

    /**
     * 使用的积分
     */
    @TableField("use_point")
    private Integer usePoint;

    /**
     * 赠送的积分
     */
    @TableField("give_point")
    private Integer givePoint;

    /**
     * VIP 减免金额，单位：分
     */
    @TableField("vip_price")
    private Integer vipPrice;

    /**
     * 售后订单 Id
     */
    @TableField("after_sale_id")
    private Long afterSaleId;

    /**
     * 售后状态
     */
    @TableField("after_sale_status")
    private Integer afterSaleStatus;

    /**
     * 商品属性
     */
    @Data
    public static class Property implements Serializable {

        /**
         * 属性 Id
         * 关联 ProductPropertyDO 的 Id 字段
         */
        private Long propertyId;

        /**
         * 属性名字
         * 关联 ProductPropertyDO 的 name 字段
         */
        private String propertyName;

        /**
         * 属性值 Id
         * 关联 ProductPropertyValueDO 的 Id 字段
         */
        private Long valueId;

        /**
         * 属性值名字
         * 关联 ProductPropertyValueDO 的 name 字段
         */
        private String valueName;
    }
}
