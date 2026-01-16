package com.frank.cloud.module.enums;

import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * BPM 模型类型的枚举
 */
@Getter
@AllArgsConstructor
public enum BpmModelTypeEnum implements ArrayValuable<Integer> {

    /**
     * BPMN 设计器
     * 参考<a href="https://bpmn.io/toolkit/bpmn-js/">BPMN 设计器</a>
     */
    BPMN(10, "BPMN 设计器"),

    /**
     * SIMPLE 设计器
     * 参考钉钉、飞书工作流的设计器
     */
    SIMPLE(20, "SIMPLE 设计器");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(BpmModelTypeEnum::getType).toArray(Integer[]::new);

    /**
     * BPM 模型类型值
     */
    private final Integer type;

    /**
     * BPM 模型类型名
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }
}
