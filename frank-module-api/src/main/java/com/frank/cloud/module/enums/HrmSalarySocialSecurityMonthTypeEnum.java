package com.frank.cloud.module.enums;

import cn.hutool.core.util.ArrayUtil;
import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * HRM 薪资对应社保月份类型枚举
 */
@Getter
@AllArgsConstructor
public enum HrmSalarySocialSecurityMonthTypeEnum implements ArrayValuable<Integer> {

    /**
     * 上月
     */
    PREVIOUS_MONTH(0, "上月"),

    /**
     * 当月
     */
    CURRENT_MONTH(1, "当月"),

    /**
     * 次月
     */
    NEXT_MONTH(2, "次月");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(HrmSalarySocialSecurityMonthTypeEnum::getType).toArray(Integer[]::new);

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

    public static HrmSalarySocialSecurityMonthTypeEnum valueOf(Integer type) {
        return ArrayUtil.firstMatch(item -> item.getType().equals(type), values());
    }
}
