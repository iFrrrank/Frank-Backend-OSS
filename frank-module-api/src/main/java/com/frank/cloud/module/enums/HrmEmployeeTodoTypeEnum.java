package com.frank.cloud.module.enums;

import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * HRM 员工待办筛选类型枚举
 */
@Getter
@AllArgsConstructor
public enum HrmEmployeeTodoTypeEnum implements ArrayValuable<Integer> {

    /**
     * 待离职
     */
    PENDING_LEAVE(2),

    /**
     * 合同到期
     */
    CONTRACT_EXPIRE(3),

    /**
     * 待转正
     */
    REGULAR(4),

    /**
     * 待入职
     */
    PENDING_ENTRY(5),

    /**
     * 员工生日
     */
    BIRTHDAY(6);

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(HrmEmployeeTodoTypeEnum::getType).toArray(Integer[]::new);

    /**
     * 类型
     */
    private final Integer type;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }
}
