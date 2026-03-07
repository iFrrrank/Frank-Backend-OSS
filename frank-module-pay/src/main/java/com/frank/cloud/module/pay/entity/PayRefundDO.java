package com.frank.cloud.module.pay.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

/**
 * 退款订单
 * 一个支付订单，可以拥有多个支付退款单
 * 即 PayOrderDO : PayRefundDO = 1 : n
 */
@Data
@Accessors(chain = true)
@TableName("pay_refund")
@EqualsAndHashCode(callSuper = true)
public class PayRefundDO extends BaseDO {

    /**
     * 支付退款单 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 外部退款号
     * 调用支付渠道时，使用该字段作为对接的退款号：
     * 1. 微信退款：对应 <a href="https://pay.weixin.qq.com/wiki/doc/api/micropay.php?chapter=9_4">申请退款</a> 的 out_refund_no 字段
     * 2. 支付宝退款：对应 <a href="https://opendocs.alipay.com/open/02e7go"统一收单交易退款接口></a> 的 out_request_no 字段
     */
    @TableField("no")
    private String no;

    /**
     * 支付应用 appId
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
     * 订单 Id
     */
    @TableField("order_id")
    private Long orderId;

    /**
     * 订单号
     */
    @TableField("order_no")
    private String orderNo;

    /**
     * 商户订单编号
     */
    @TableField("merchant_order_id")
    private String merchantOrderId;

    /**
     * 商户退款订单号
     */
    @TableField("merchant_refund_id")
    private String merchantRefundId;

    /**
     * 异步通知地址
     */
    @TableField("notify_url")
    private String notifyUrl;

    /**
     * 退款状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 支付金额，单位：分
     */
    @TableField("pay_price")
    private Integer payPrice;

    /**
     * 退款金额，单位：分
     */
    @TableField("refund_price")
    private Integer refundPrice;

    /**
     * 退款原因
     */
    @TableField("reason")
    private String reason;

    /**
     * 用户 IP
     */
    @TableField("user_ip")
    private String userIp;

    /**
     * 支付渠道订单号
     */
    @TableField("channel_order_no")
    private String channelOrderNo;

    /**
     * 支付渠道退款单号
     * 1. 微信退款：对应 <a href="https://pay.weixin.qq.com/wiki/doc/api/micropay.php?chapter=9_4">申请退款</a> 的 refund_id 字段
     * 2. 支付宝退款：没有字段
     */
    @TableField("channel_refund_no")
    private String channelRefundNo;

    /**
     * 退款成功时间
     */
    @TableField("success_time")
    private LocalDateTime successTime;

    /**
     * 调用渠道的错误码
     */
    @TableField("channel_error_code")
    private String channelErrorCode;

    /**
     * 调用渠道的错误提示
     */
    @TableField("channel_error_msg")
    private String channelErrorMsg;

    /**
     * 支付渠道的同步/异步通知的内容
     */
    @TableField("channel_notify_data")
    private String channelNotifyData;
}
