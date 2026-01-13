package com.frank.cloud.module.enums;

import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

/**
 * 交易售后方式
 */
@RequiredArgsConstructor
@Getter
public enum AfterSaleWayEnum implements ArrayValuable<Integer> {

    /**
     * 仅退款
     */
    REFUND(10, "仅退款"),

    /**
     * 退货退款
     */
    RETURN_AND_REFUND(20, "退货退款");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(AfterSaleWayEnum::getWay).toArray(Integer[]::new);

    /**
     * 交易售后方式值
     */
    private final Integer way;

    /**
     * 交易售后方式名
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }
}
