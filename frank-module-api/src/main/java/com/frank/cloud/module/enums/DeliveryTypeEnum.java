package com.frank.cloud.module.enums;

import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * 配送方式枚举
 */
@Getter
@AllArgsConstructor
public enum DeliveryTypeEnum implements ArrayValuable<Integer> {

    /**
     * 快递发货
     */
    EXPRESS(1, "快递发货"),

    /**
     * 用户自提
     */
    PICK_UP(2, "用户自提");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(DeliveryTypeEnum::getType).toArray(Integer[]::new);

    /**
     * 配送方式编码
     */
    private final Integer type;

    /**
     * 配送方式名称
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }
}
