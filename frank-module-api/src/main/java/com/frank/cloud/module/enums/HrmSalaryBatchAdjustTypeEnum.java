package com.frank.cloud.module.enums;

import cn.hutool.core.util.ArrayUtil;
import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * HRM 批量调薪方式枚举
 */
@Getter
@AllArgsConstructor
public enum HrmSalaryBatchAdjustTypeEnum implements ArrayValuable<Integer> {

    /**
     * 按比例
     */
    PERCENT(1, "按比例"),

    /**
     * 按金额
     */
    AMOUNT(2, "按金额");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(HrmSalaryBatchAdjustTypeEnum::getType).toArray(Integer[]::new);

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

    public static HrmSalaryBatchAdjustTypeEnum valueOf(Integer type) {
        return ArrayUtil.firstMatch(item -> item.getType().equals(type), values());
    }
}
