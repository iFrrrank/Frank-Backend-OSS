package com.frank.cloud.module.trade.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import com.frank.cloud.framework.mybatis.core.type.IntegerListTypeHandler;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@ToString
@Accessors(chain = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName(value = "trade_config", autoResultMap = true)
@EqualsAndHashCode(callSuper = true)
public class TradeConfigDO extends BaseDO {

    /**
     * 交易中心配置 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 售后退款理由
     */
    @TableField(value = "after_sale_refund_reasons", typeHandler = JacksonTypeHandler.class)
    private List<String> afterSaleRefundReasons;

    /**
     * 售后退货理由
     */
    @TableField(value = "after_sale_return_reasons", typeHandler = JacksonTypeHandler.class)
    private List<String> afterSaleReturnReasons;

    /**
     * 是否启用全场包邮
     */
    @TableField("delivery_express_free_enabled")
    private Boolean deliveryExpressFreeEnabled;

    /**
     * 全场包邮的最小金额，单位：分
     */
    @TableField("delivery_express_free_price")
    private Integer deliveryExpressFreePrice;

    /**
     * 是否开启自提
     */
    @TableField("delivery_pick_up_enabled")
    private Boolean deliveryPickUpEnabled;

    /**
     * 是否启用分佣
     */
    @TableField("brokerage_enabled")
    private Boolean brokerageEnabled;

    /**
     * 分佣模式，1：人人分销；2：指定分销
     */
    @TableField("brokerage_enabled_condition")
    private Byte brokerageEnabledCondition;

    /**
     * 分销关系绑定模式，1：没有推广人；2：新用户；3：扫码覆盖
     */
    @TableField("brokerage_bind_mode")
    private Byte brokerageBindMode;

    /**
     * 分销海报图地址数组
     */
    @TableField(value = "brokerage_poster_urls", typeHandler = JacksonTypeHandler.class)
    private List<String> brokeragePosterUrls;

    /**
     * 一级返佣比例
     */
    @TableField("brokerage_first_percent")
    private Integer brokerageFirstPercent;

    /**
     * 二级返佣比例
     */
    @TableField("brokerage_second_percent")
    private Integer brokerageSecondPercent;

    /**
     * 用户提现最低金额
     */
    @TableField("brokerage_withdraw_min_price")
    private Integer brokerageWithdrawMinPrice;

    /**
     * 提现手续费百分比
     */
    @TableField("brokerage_withdraw_fee_percent")
    private Integer brokerageWithdrawFeePercent;

    /**
     * 佣金冻结时间(天)
     */
    @TableField("brokerage_frozen_days")
    private Integer brokerageFrozenDays;

    /**
     * 提现方式，1：钱包；2：银行卡；3：微信；4：支付宝
     */
    @TableField(value = "brokerage_withdraw_types", typeHandler = IntegerListTypeHandler.class)
    private List<Integer> brokerageWithdrawTypes;
}
