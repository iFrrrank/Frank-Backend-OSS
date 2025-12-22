package com.frank.cloud.module.enums;

import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * 数据范围枚举类
 * 用于实现数据级别的权限
 */
@Getter
@AllArgsConstructor
public enum DataScopeEnum implements ArrayValuable<Integer> {

    /**
     * 全部数据权限
     */
    ALL(1),

    /**
     * 指定部门数据权限
     */
    DEPT_CUSTOM(2),

    /**
     * 部门数据权限
     */
    DEPT_ONLY(3),

    /**
     * 部门及以下数据权限
     */
    DEPT_AND_CHILD(4),

    /**
     * 仅本人数据权限
     */
    SELF(5);

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(DataScopeEnum::getScope).toArray(Integer[]::new);

    /**
     * 范围
     */
    private final Integer scope;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }
}
