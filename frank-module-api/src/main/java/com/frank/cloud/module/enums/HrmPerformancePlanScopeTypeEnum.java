package com.frank.cloud.module.enums;

import cn.hutool.core.util.ArrayUtil;
import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * HRM 绩效计划考评范围类型枚举
 */
@Getter
@AllArgsConstructor
public enum HrmPerformancePlanScopeTypeEnum implements ArrayValuable<Integer> {

    /**
     * 员工部门
     */
    EMPLOYEE_DEPT(1, "员工部门"),

    /**
     * 聘用形式
     */
    EMPLOYMENT(2, "聘用形式"),

    /**
     * 排除员工
     */
    EXCLUDED_EMPLOYEE(3, "排除员工");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(HrmPerformancePlanScopeTypeEnum::getType).toArray(Integer[]::new);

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

    public static HrmPerformancePlanScopeTypeEnum valueOf(Integer type) {
        return ArrayUtil.firstMatch(item -> item.getType().equals(type), values());
    }
}
