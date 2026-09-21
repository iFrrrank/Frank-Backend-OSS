package com.frank.cloud.module.enums;

import cn.hutool.core.util.ArrayUtil;
import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * HRM 员工离职类型枚举
 */
@Getter
@AllArgsConstructor
public enum HrmEmployeeQuitTypeEnum implements ArrayValuable<Integer> {

    /**
     * 主动离职
     */
    VOLUNTARY(1, "主动离职"),

    /**
     * 被动离职
     */
    INVOLUNTARY(2, "被动离职"),

    /**
     * 退休
     */
    RETIREMENT(3, "退休");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(HrmEmployeeQuitTypeEnum::getType).toArray(Integer[]::new);

    /**
     * 类型
     */
    private final Integer type;

    /**
     * 名字
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }

    public static HrmEmployeeQuitTypeEnum valueOf(Integer type) {
        return ArrayUtil.firstMatch(item -> item.getType().equals(type), values());
    }
}
