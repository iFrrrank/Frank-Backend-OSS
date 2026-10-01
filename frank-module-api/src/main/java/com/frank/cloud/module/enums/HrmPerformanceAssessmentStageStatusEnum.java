package com.frank.cloud.module.enums;

import cn.hutool.core.util.ArrayUtil;
import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * HRM 员工绩效考核阶段状态枚举
 */
@Getter
@AllArgsConstructor
public enum HrmPerformanceAssessmentStageStatusEnum implements ArrayValuable<Integer> {

    /**
     * 未处理
     */
    NOT_PROCESSED(0, "未处理"),

    /**
     * 已处理
     */
    PROCESSED(1, "已处理"),

    /**
     * 待处理
     */
    PENDING(2, "待处理"),

    /**
     * 已驳回
     */
    REJECTED(3, "已驳回"),

    /**
     * 处理中
     */
    PROCESSING(4, "处理中"),

    /**
     * 已申诉
     */
    APPEALED(5, "已申诉");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(HrmPerformanceAssessmentStageStatusEnum::getStatus).toArray(Integer[]::new);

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

    public static HrmPerformanceAssessmentStageStatusEnum valueOf(Integer status) {
        return ArrayUtil.firstMatch(item -> item.getStatus().equals(status), values());
    }
}
