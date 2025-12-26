package com.frank.cloud.module.pay.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * 退款订单
 */
@Data
@Accessors(chain = true)
@TableName("pay_refund")
public class PayRefundDO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 支付退款单 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 外部退款号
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
    private Long payPrice;

    /**
     * 退款金额，单位：分
     */
    @TableField("refund_price")
    private Long refundPrice;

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
     */
    @TableField("channel_refund_no")
    private String channelRefundNo;

    /**
     * 退款成功时间
     */
    @TableField("success_time")
    private Date successTime;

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

    /**
     * 创建者
     */
    @TableField("creator")
    private String creator;

    /**
     * 更新者
     */
    @TableField("updater")
    private String updater;

    /**
     * 创建时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 更新时间
     */
    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;

    /**
     * 逻辑删除，0：否；1：是
     */
    @TableField("is_deleted")
    private Boolean isDeleted;
}
