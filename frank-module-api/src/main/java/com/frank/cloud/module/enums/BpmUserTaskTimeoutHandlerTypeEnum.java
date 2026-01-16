package com.frank.cloud.module.enums;

import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * 用户任务超时处理类型枚举
 */
@Getter
@AllArgsConstructor
public enum BpmUserTaskTimeoutHandlerTypeEnum implements ArrayValuable<Integer> {

    /**
     * 自动提醒
     */
    REMINDER(1, "自动提醒"),

    /**
     * 自动同意
     */
    APPROVE(2, "自动同意"),

    /**
     * 自动拒绝
     */
    REJECT(3, "自动拒绝");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(BpmUserTaskTimeoutHandlerTypeEnum::getType).toArray(Integer[]::new);
    /**
     * 超时处理类型值
     */
    private final Integer type;
    /**
     * 超时处理类型名
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }
}
