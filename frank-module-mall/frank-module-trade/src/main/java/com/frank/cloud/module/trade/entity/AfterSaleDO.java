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

import java.time.LocalDateTime;
import java.util.List;

@Data
@ToString
@Accessors(chain = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName(value = "trade_after_sale", autoResultMap = true)
@EqualsAndHashCode(callSuper = true)
public class AfterSaleDO extends BaseDO {

    /**
     * 售后 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 售后单号
     */
    @TableField("no")
    private String no;

    /**
     * 售后类型
     */
    @TableField("type")
    private Byte type;

    /**
     * 售后状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 售后方式
     */
    @TableField("way")
    private Byte way;

    /**
     * 用户 Id
     */
    @TableField("user_id")
    private Long userId;

    /**
     * 申请原因
     */
    @TableField("apply_reason")
    private String applyReason;

    /**
     * 补充描述
     */
    @TableField("apply_description")
    private String applyDescription;

    /**
     * 补充凭证图片
     */
    @TableField(value = "apply_pic_urls", typeHandler = JacksonTypeHandler.class)
    private List<String> applyPicUrls;

    /**
     * 订单 Id
     */
    @TableField("order_id")
    private Long orderId;

    /**
     * 订单流水号
     */
    @TableField("order_no")
    private String orderNo;

    /**
     * 订单项 Id
     */
    @TableField("order_item_Id")
    private Long orderItemId;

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
    private List<TradeOrderItemDO.Property> properties;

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
     * 审批时间
     */
    @TableField("audit_time")
    private LocalDateTime auditTime;

    /**
     * 审批人
     */
    @TableField("audit_user_id")
    private Long auditUserId;

    /**
     * 审批备注
     */
    @TableField("audit_reason")
    private String auditReason;

    /**
     * 退款金额，单位：分
     */
    @TableField("refund_price")
    private Integer refundPrice;

    /**
     * 支付退款 Id
     */
    @TableField("pay_refund_id")
    private Long payRefundId;

    /**
     * 退款时间
     */
    @TableField("refund_time")
    private LocalDateTime refundTime;

    /**
     * 退货物流公司 Id
     */
    @TableField("logistics_id")
    private Long logisticsId;

    /**
     * 退货物流单号
     */
    @TableField("logistics_no")
    private String logisticsNo;

    /**
     * 退货时间
     */
    @TableField("delivery_time")
    private LocalDateTime deliveryTime;

    /**
     * 收货时间
     */
    @TableField("receive_time")
    private LocalDateTime receiveTime;

    /**
     * 收货备注
     */
    @TableField("receive_reason")
    private String receiveReason;
}
