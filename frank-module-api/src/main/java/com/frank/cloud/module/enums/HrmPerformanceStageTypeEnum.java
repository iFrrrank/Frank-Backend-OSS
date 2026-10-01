package com.frank.cloud.module.enums;

import cn.hutool.core.util.ArrayUtil;
import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * HRM 绩效阶段类型枚举
 */
@Getter
@AllArgsConstructor
public enum HrmPerformanceStageTypeEnum implements ArrayValuable<Integer> {

    /**
     * 未开始
     */
    NOT_STARTED(0, "未开始"),

    /**
     * 员工填写
     */
    FILL_QUOTA(1, "员工填写"),

    /**
     * 目标确认
     */
    TARGET_CONFIRM(2, "目标确认"),

    /**
     * 自评
     */
    SELF_SCORE(3, "自评"),

    /**
     * 他人评分
     */
    OTHER_SCORE(4, "他人评分"),

    /**
     * 结果审核
     */
    RESULT_AUDIT(5, "结果审核"),

    /**
     * 结果确认
     */
    RESULT_CONFIRM(6, "结果确认"),

    /**
     * 申诉确认
     */
    APPEAL_CONFIRM(7, "申诉确认"),

    /**
     * 归档
     */
    ARCHIVED(8, "归档"),

    /**
     * 执行中
     */
    EXECUTING(9, "执行中"),

    /**
     * 结束
     */
    END(10, "结束");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(HrmPerformanceStageTypeEnum::getType).toArray(Integer[]::new);

    public static final List<Integer> REVIEW_TYPES = Collections.unmodifiableList(Arrays.asList(SELF_SCORE.getType(), OTHER_SCORE.getType()));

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

    public static HrmPerformanceStageTypeEnum valueOf(Integer type) {
        return ArrayUtil.firstMatch(item -> item.getType().equals(type), values());
    }
}
