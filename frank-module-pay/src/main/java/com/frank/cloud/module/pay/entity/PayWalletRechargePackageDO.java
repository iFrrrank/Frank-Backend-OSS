package com.frank.cloud.module.pay.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 会员钱包充值套餐 DO
 * 通过充值套餐时，可以赠送一定金额；
 */
@Data
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
@TableName(value = "pay_wallet_recharge_package")
public class PayWalletRechargePackageDO extends BaseDO {

    /**
     * 充值套餐 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 套餐名
     */
    @TableField("name")
    private String name;

    /**
     * 支付金额
     */
    @TableField("pay_price")
    private Integer payPrice;

    /**
     * 赠送金额
     */
    @TableField("bonus_price")
    private Integer bonusPrice;

    /**
     * 状态
     * 枚举 {@link CommonStatusEnum}
     */
    @TableField("status")
    private Integer status;
}
