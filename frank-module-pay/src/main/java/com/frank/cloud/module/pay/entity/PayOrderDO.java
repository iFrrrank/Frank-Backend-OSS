package com.frank.cloud.module.pay.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@TableName("pay_order")
@EqualsAndHashCode(callSuper = true)
public class PayOrderDO extends BaseDO {

    /**
     * 订单 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 支付应用 Id
     */
    @TableField("app_id")
    private Long appId;

    /**
     * 支付渠道 Id
     */
    @TableField("channel_id")
    private Long channelId;

    /**
     * 支付渠道编码
     */
    @TableField("channel_code")
    private String channelCode;

    /**
     * 商户订单 Id
     */
    @TableField("merchant_order_id")
    private String merchantOrderId;

    /**
     * 商品标题
     */
    @TableField("subject")
    private String subject;

    /**
     * 商品描述信息
     */
    @TableField("body")
    private String body;

    /**
     * 异步通知地址
     */
    @TableField("notify_url")
    private String notifyUrl;

    /**
     * 支付金额，单位：分
     */
    @TableField("price")
    private Integer price;

    /**
     * 支付渠道手续费，单位：百分比
     */
    @TableField("channel_fee_rate")
    private Double channelFeeRate;

    /**
     * 支付渠道手续金额，单位：分
     */
    @TableField("channel_fee_price")
    private Integer channelFeePrice;

    /**
     * 支付状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 用户 IP
     */
    @TableField("user_ip")
    private String userIp;

    /**
     * 订单失效时间
     */
    @TableField("expire_time")
    private LocalDateTime expireTime;

    /**
     * 订单支付成功时间
     */
    @TableField("success_time")
    private LocalDateTime successTime;

    /**
     * 支付成功的订单拓展单编号
     */
    @TableField("extension_id")
    private Long extensionId;

    /**
     * 支付成功的外部订单号
     */
    @TableField("no")
    private String no;

    /**
     * 退款总金额，单位：分
     */
    @TableField("refund_price")
    private Integer refundPrice;

    /**
     * 支付渠道用户 Id
     */
    @TableField("channel_user_id")
    private String channelUserId;

    /**
     * 支付渠道订单号
     */
    @TableField("channel_order_no")
    private String channelOrderNo;
}
