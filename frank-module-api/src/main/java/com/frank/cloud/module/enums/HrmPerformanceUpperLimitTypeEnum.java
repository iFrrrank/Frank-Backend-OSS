package com.frank.cloud.module.enums;

import cn.hutool.core.util.ArrayUtil;
import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * HRM 绩效评分上限类型枚举
 */
@Getter
@AllArgsConstructor
public enum HrmPerformanceUpperLimitTypeEnum implements ArrayValuable<Integer> {

    /**
     * 统一上限
     */
    UNIFIED(1, "统一上限");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(HrmPerformanceUpperLimitTypeEnum::getType).toArray(Integer[]::new);

    /**
     * 类型
     */
    private final Integer type;

    /**
     * 名称
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }

    public static HrmPerformanceUpperLimitTypeEnum valueOf(Integer type) {
        return ArrayUtil.firstMatch(item -> item.getType().equals(type), values());
    }
}
