package com.frank.cloud.module.enums;

import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * 钱包交易业务分类
 */
@AllArgsConstructor
@Getter
public enum PayWalletBizTypeEnum implements ArrayValuable<Integer> {

    /**
     * 充值
     */
    RECHARGE(1, "充值"),

    /**
     * 充值退款
     */
    RECHARGE_REFUND(2, "充值退款"),

    /**
     * 支付
     */
    PAYMENT(3, "支付"),

    /**
     * 支付退款
     */
    PAYMENT_REFUND(4, "支付退款"),

    /**
     * 更新余额
     */
    UPDATE_BALANCE(5, "更新余额"),

    /**
     * 转账
     */
    TRANSFER(6, "转账");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(PayWalletBizTypeEnum::getType).toArray(Integer[]::new);
    /**
     * 业务分类
     */
    private final Integer type;
    /**
     * 说明
     */
    private final String description;

    public static PayWalletBizTypeEnum valueOf(Integer type) {
        return Arrays.stream(values()).filter(item -> item.getType().equals(type)).findFirst().orElse(null);
    }

    @Override
    public Integer[] array() {
        return ARRAYS;
    }
}
