package com.frank.cloud.module.enums;

import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * BPM 延迟器类型枚举
 */
@Getter
@AllArgsConstructor
public enum BpmDelayTimerTypeEnum implements ArrayValuable<Integer> {

    /**
     * 固定时长
     */
    FIXED_TIME_DURATION(1, "固定时长"),

    /**
     * 固定日期
     */
    FIXED_DATE_TIME(2, "固定日期");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(BpmDelayTimerTypeEnum::getType).toArray(Integer[]::new);
    /**
     * 延迟器类型值
     */
    private final Integer type;
    /**
     * 延迟器类型名
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }
}
