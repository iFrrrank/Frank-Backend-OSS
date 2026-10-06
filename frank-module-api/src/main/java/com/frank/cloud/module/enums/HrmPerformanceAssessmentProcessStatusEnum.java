package com.frank.cloud.module.enums;

import cn.hutool.core.util.ArrayUtil;
import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * HRM 员工绩效处理状态枚举
 */
@Getter
@AllArgsConstructor
public enum HrmPerformanceAssessmentProcessStatusEnum implements ArrayValuable<Integer> {

    /**
     * 进行中
     */
    PROCESSING(1, "进行中"),

    /**
     * 已完成
     */
    FINISHED(2, "已完成");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(HrmPerformanceAssessmentProcessStatusEnum::getStatus).toArray(Integer[]::new);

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

    public static HrmPerformanceAssessmentProcessStatusEnum valueOf(Integer status) {
        return ArrayUtil.firstMatch(item -> item.getStatus().equals(status), values());
    }
}
