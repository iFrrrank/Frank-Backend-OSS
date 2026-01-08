package com.frank.cloud.module.enums;

import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * 营销条件类型枚举
 */
@AllArgsConstructor
@Getter
public enum PromotionConditionTypeEnum implements ArrayValuable<Integer> {

    /**
     * 满 N 元
     */
    PRICE(10, "满 N 元"),

    /**
     * 满 N 件
     */
    COUNT(20, "满 N 件");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(PromotionConditionTypeEnum::getType).toArray(Integer[]::new);

    /**
     * 营销条件类型值
     */
    private final Integer type;

    /**
     * 营销条件类型名
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }
}
