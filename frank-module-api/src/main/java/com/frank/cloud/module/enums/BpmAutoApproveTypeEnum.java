package com.frank.cloud.module.enums;

import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * BPM 自动去重类型的枚举
 */
@Getter
@AllArgsConstructor
public enum BpmAutoApproveTypeEnum implements ArrayValuable<Integer> {

    /**
     * 不自动通过
     */
    NONE(0, "不自动通过"),

    /**
     * 仅审批一次，后续重复的审批节点均自动通过
     */
    APPROVE_ALL(1, "仅审批一次，后续重复的审批节点均自动通过"),

    /**
     * 仅针对连续审批的节点自动通过
     */
    APPROVE_SEQUENT(2, "仅针对连续审批的节点自动通过");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(BpmAutoApproveTypeEnum::getType).toArray(Integer[]::new);

    /**
     * BPM 自动去重类型值
     */
    private final Integer type;

    /**
     * BPM 自动去重类型名
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }
}
