package com.frank.cloud.module.enums;

import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

/**
 * 交易售后类型
 */
@RequiredArgsConstructor
@Getter
public enum AfterSaleTypeEnum implements ArrayValuable<Integer> {

    /**
     * 售中退款
     * 交易完成前买家申请退款
     */
    IN_SALE(10, "售中退款"),

    /**
     * 售后退款
     * 交易完成后买家申请退款
     */
    AFTER_SALE(20, "售后退款");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(AfterSaleTypeEnum::getType).toArray(Integer[]::new);

    /**
     * 交易售后类型值
     */
    private final Integer type;

    /**
     * 交易售后类型名
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }
}
