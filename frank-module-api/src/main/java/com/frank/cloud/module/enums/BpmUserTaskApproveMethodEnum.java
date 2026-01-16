package com.frank.cloud.module.enums;

import cn.hutool.core.util.ArrayUtil;
import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * BPM 多人审批方式的枚举
 */
@Getter
@AllArgsConstructor
public enum BpmUserTaskApproveMethodEnum implements ArrayValuable<Integer> {

    /**
     * 随机挑选一人审批
     */
    RANDOM(1, "随机挑选一人审批", null),

    /**
     * 多人会签（按通过比例）
     */
    RATIO(2, "多人会签（按通过比例）", "${ nrOfCompletedInstances/nrOfInstances >= %s}"),

    /**
     * 多人或签（一人通过或拒绝）
     */
    ANY(3, "多人或签（一人通过或拒绝）", "${ nrOfCompletedInstances > 0 }"),

    /**
     * 依次审批
     */
    SEQUENTIAL(4, "依次审批", "${ nrOfCompletedInstances >= nrOfInstances }");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(BpmUserTaskApproveMethodEnum::getMethod).toArray(Integer[]::new);
    /**
     * 审批方式
     */
    private final Integer method;
    /**
     * 审批名字
     */
    private final String name;
    /**
     * 完成表达式
     */
    private final String completionCondition;

    public static BpmUserTaskApproveMethodEnum valueOf(Integer method) {
        return ArrayUtil.firstMatch(item -> item.getMethod().equals(method), values());
    }

    @Override
    public Integer[] array() {
        return ARRAYS;
    }
}
