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

import java.time.LocalDateTime;

@Data
@ToString
@Accessors(chain = true)
@TableName("trade_statistics")
@EqualsAndHashCode(callSuper = true)
public class TradeStatisticsDO extends BaseDO {

    /**
     * Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 统计日期
     */
    @TableField("time")
    private LocalDateTime time;

    /**
     * 创建订单数
     */
    @TableField("order_create_count")
    private Integer orderCreateCount;

    /**
     * 支付订单商品数
     */
    @TableField("order_pay_count")
    private Integer orderPayCount;

    /**
     * 总支付金额，单位：分
     */
    @TableField("order_pay_price")
    private Integer orderPayPrice;

    /**
     * 退款订单数
     */
    @TableField("after_sale_count")
    private Integer afterSaleCount;

    /**
     * 总退款金额，单位：分
     */
    @TableField("after_sale_refund_price")
    private Integer afterSaleRefundPrice;

    /**
     * 佣金金额（已结算），单位：分
     */
    @TableField("brokerage_settlement_price")
    private Integer brokerageSettlementPrice;

    /**
     * 总支付金额（余额），单位：分
     */
    @TableField("wallet_pay_price")
    private Integer walletPayPrice;

    /**
     * 充值订单数
     */
    @TableField("recharge_pay_count")
    private Integer rechargePayCount;

    /**
     * 充值金额，单位：分
     */
    @TableField("recharge_pay_price")
    private Integer rechargePayPrice;

    /**
     * 充值退款订单数
     */
    @TableField("recharge_refund_count")
    private Integer rechargeRefundCount;

    /**
     * 充值退款金额，单位：分
     */
    @TableField("recharge_refund_price")
    private Integer rechargeRefundPrice;
}
