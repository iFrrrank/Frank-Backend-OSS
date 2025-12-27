package com.frank.cloud.module.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 支付通知类型
 */
@Getter
@AllArgsConstructor
public enum PayNotifyTypeEnum {

    /**
     * 支付单
     */
    ORDER(1, "支付单"),

    /**
     * 退款单
     */
    REFUND(2, "退款单"),

    /**
     * 转账单
     */
    TRANSFER(3, "转账单");

    /**
     * 类型
     */
    private final Integer type;

    /**
     * 名字
     */
    private final String name;
}
