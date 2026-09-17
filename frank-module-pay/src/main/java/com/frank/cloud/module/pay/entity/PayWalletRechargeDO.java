package com.frank.cloud.module.pay.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import com.frank.cloud.module.enums.PayRefundStatusEnum;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

/**
 * 会员钱包充值
 */
@Data
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
@TableName(value = "pay_wallet_recharge")
public class PayWalletRechargeDO extends BaseDO {

    /**
     * 充值记录 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 钱包 Id
     * 关联 {@link PayWalletDO#getId()}
     */
    @TableField("wallet_id")
    private Long walletId;

    /**
     * 用户实际到账余额
     * 例如充 100 送 20，则该值是 120
     */
    @TableField("total_price")
    private Integer totalPrice;

    /**
     * 实际支付金额
     */
    @TableField("pay_price")
    private Integer payPrice;

    /**
     * 钱包赠送金额
     */
    @TableField("bonus_price")
    private Integer bonusPrice;

    /**
     * 充值套餐 Id
     * 关联 {@link PayWalletRechargeDO#getPackageId()} 字段
     */
    @TableField("package_id")
    private Long packageId;

    /**
     * 是否已支付
     * 1：已支付
     * 0：未支付
     */
    @TableField("pay_status")
    private Boolean payStatus;

    /**
     * 支付订单编号
     * 关联 {@link PayOrderDO#getId()}
     */
    @TableField("pay_order_id")
    private Long payOrderId;

    /**
     * 支付成功的支付渠道
     * 冗余 {@link PayOrderDO#getChannelCode()}
     */
    @TableField("pay_channel_code")
    private String payChannelCode;

    /**
     * 订单支付时间
     */
    @TableField("pay_time")
    private LocalDateTime payTime;

    /**
     * 支付退款单编号
     * 关联 {@link PayRefundDO#getId()}
     */
    @TableField("pay_refund_id")
    private Long payRefundId;

    /**
     * 退款金额，包含赠送金额
     */
    @TableField("refund_total_price")
    private Integer refundTotalPrice;

    /**
     * 退款支付金额
     */
    @TableField("refund_pay_price")
    private Integer refundPayPrice;

    /**
     * 退款钱包赠送金额
     */
    @TableField("refund_bonus_price")
    private Integer refundBonusPrice;

    /**
     * 退款时间
     */
    @TableField("refund_time")
    private LocalDateTime refundTime;

    /**
     * 退款状态
     * 枚举 {@link PayRefundStatusEnum}
     */
    @TableField("refund_status")
    private Integer refundStatus;
}
