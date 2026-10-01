package com.frank.cloud.module.enums;

import cn.hutool.core.util.ArrayUtil;
import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * HRM 绩效申诉超期处理动作枚举
 */
@Getter
@AllArgsConstructor
public enum HrmPerformanceAppealTimeoutActionEnum implements ArrayValuable<Integer> {

    /**
     * 自动拒绝
     */
    REJECT(1, "自动拒绝"),

    /**
     * 自动通过
     */
    APPROVE(2, "自动通过");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(HrmPerformanceAppealTimeoutActionEnum::getAction).toArray(Integer[]::new);

    /**
     * 动作
     */
    private final Integer action;

    /**
     * 名称
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }

    public static HrmPerformanceAppealTimeoutActionEnum valueOf(Integer action) {
        return ArrayUtil.firstMatch(item -> item.getAction().equals(action), values());
    }
}
