package com.frank.cloud.module.enums;

import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * HRM 首页人事概况筛选类型枚举
 */
@Getter
@AllArgsConstructor
public enum HrmEmployeeSurveyTypeEnum implements ArrayValuable<Integer> {

    /**
     * 入职
     */
    ENTRY(1, "入职"),

    /**
     * 离职
     */
    LEAVE(2, "离职"),

    /**
     * 转正
     */
    REGULAR(3, "转正"),

    /**
     * 调岗
     */
    TRANSFER(4, "调岗"),

    /**
     * 待入职
     */
    PENDING_ENTRY(5, "待入职"),

    /**
     * 待离职
     */
    PENDING_LEAVE(6, "待离职");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(HrmEmployeeSurveyTypeEnum::getType).toArray(Integer[]::new);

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
}
