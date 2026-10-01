package com.frank.cloud.module.enums;

import cn.hutool.core.util.ArrayUtil;
import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * HRM 绩效计划状态枚举
 */
@Getter
@AllArgsConstructor
public enum HrmPerformancePlanStatusEnum implements ArrayValuable<Integer> {

    /**
     * 草稿
     */
    DRAFT(1, "草稿"),

    /**
     * 未开始
     */
    NOT_STARTED(2, "未开始"),

    /**
     * 进行中
     */
    RUNNING(3, "进行中"),

    /**
     * 已归档
     */
    ARCHIVED(4, "已归档"),

    /**
     * 已终止
     */
    TERMINATED(5, "已终止");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(HrmPerformancePlanStatusEnum::getStatus).toArray(Integer[]::new);

    /**
     * 状态
     */
    private final Integer status;

    /**
     * 名称
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }

    public static HrmPerformancePlanStatusEnum valueOf(Integer status) {
        return ArrayUtil.firstMatch(item -> item.getStatus().equals(status), values());
    }
}
