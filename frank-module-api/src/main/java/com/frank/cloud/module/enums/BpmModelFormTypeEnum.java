package com.frank.cloud.module.enums;

import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * BPM 模型的表单类型的枚举
 */
@Getter
@AllArgsConstructor
public enum BpmModelFormTypeEnum implements ArrayValuable<Integer> {

    /**
     * 流程表单
     */
    NORMAL(10, "流程表单"),

    /**
     * 业务表单
     * 业务自己定义的表单，自己进行数据的存储
     */
    CUSTOM(20, "业务表单");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(BpmModelFormTypeEnum::getType).toArray(Integer[]::new);


    /**
     * BPM 模型的表单类型值
     */
    private final Integer type;

    /**
     * BPM 模型的表单类型名
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }
}
