package com.frank.cloud.module.enums;

import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * BPM HTTP 请求参数设置类型。用于 Simple 设计器任务监听器和触发器配置。
 */
@Getter
@AllArgsConstructor
public enum BpmHttpRequestParamTypeEnum implements ArrayValuable<Integer> {

    /**
     * 固定值
     */
    FIXED_VALUE(1, "固定值"),

    /**
     * 表单
     */
    FROM_FORM(2, "表单");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(BpmHttpRequestParamTypeEnum::getType).toArray(Integer[]::new);
    /**
     * 请求参数设置类型值
     */
    private final Integer type;
    /**
     * 请求参数设置类型名
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }
}
