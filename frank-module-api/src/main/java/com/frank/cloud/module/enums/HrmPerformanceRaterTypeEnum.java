package com.frank.cloud.module.enums;

import cn.hutool.core.util.ArrayUtil;
import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * HRM 绩效评分人类型枚举
 */
@Getter
@AllArgsConstructor
public enum HrmPerformanceRaterTypeEnum implements ArrayValuable<Integer> {

    /**
     * 上级
     */
    SUPERIOR(1, "上级"),

    /**
     * 部门负责人
     */
    DEPT_LEADER(2, "部门负责人"),

    /**
     * 指定评分人
     */
    SPECIFIED(3, "指定评分人"),

    /**
     * 被考核人
     */
    SELF(4, "被考核人");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(HrmPerformanceRaterTypeEnum::getType).toArray(Integer[]::new);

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

    public static HrmPerformanceRaterTypeEnum valueOf(Integer type) {
        return ArrayUtil.firstMatch(item -> item.getType().equals(type), values());
    }
}
