package com.frank.cloud.module.enums;

import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * CRM 回款方式枚举
 */
@Getter
@AllArgsConstructor
public enum CrmReceivableReturnTypeEnum implements ArrayValuable<Integer> {

    /**
     * 支票
     */
    CHECK(1, "支票"),

    /**
     * 现金
     */
    CASH(2, "现金"),

    /**
     * 邮政汇款
     */
    POSTAL_REMITTANCE(3, "邮政汇款"),

    /**
     * 电汇
     */
    TELEGRAPHIC_TRANSFER(4, "电汇"),

    /**
     * 网上转账
     */
    ONLINE_TRANSFER(5, "网上转账"),

    /**
     * 支付宝
     */
    ALIPAY(6, "支付宝"),

    /**
     * 微信支付
     */
    WECHAT_PAY(7, "微信支付"),

    /**
     * 其它
     */
    OTHER(8, "其它");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(CrmReceivableReturnTypeEnum::getType).toArray(Integer[]::new);

    /**
     * 回款方式类型
     */
    private final Integer type;

    /**
     * 回款方式名称
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }
}
