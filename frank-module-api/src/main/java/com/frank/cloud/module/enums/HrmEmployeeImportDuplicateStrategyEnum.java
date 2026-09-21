package com.frank.cloud.module.enums;

import cn.hutool.core.util.ArrayUtil;
import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * HRM 员工导入重复数据处理策略枚举
 */
@Getter
@AllArgsConstructor
public enum HrmEmployeeImportDuplicateStrategyEnum implements ArrayValuable<Integer> {

    /**
     * 跳过
     */
    SKIP(1, "跳过"),

    /**
     * 覆盖
     */
    UPDATE(2, "覆盖"),

    /**
     * 判失败
     */
    FAIL(3, "判失败");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(HrmEmployeeImportDuplicateStrategyEnum::getStrategy).toArray(Integer[]::new);

    /**
     * 策略
     */
    private final Integer strategy;

    /**
     * 名称
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }

    public static HrmEmployeeImportDuplicateStrategyEnum valueOf(Integer strategy) {
        return ArrayUtil.firstMatch(item -> item.getStrategy().equals(strategy), values());
    }
}
