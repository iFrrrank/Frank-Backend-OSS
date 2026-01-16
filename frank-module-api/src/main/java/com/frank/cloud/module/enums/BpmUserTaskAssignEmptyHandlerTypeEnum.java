package com.frank.cloud.module.enums;

import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

/**
 * BPM 用户任务的审批人为空时，处理类型枚举
 */
@RequiredArgsConstructor
@Getter
public enum BpmUserTaskAssignEmptyHandlerTypeEnum implements ArrayValuable<Integer> {

    /**
     * 自动通过
     */
    APPROVE(1),

    /**
     * 自动拒绝
     */
    REJECT(2),

    /**
     * 指定人员审批
     */
    ASSIGN_USER(3),

    /**
     * 转交给流程管理员
     */
    ASSIGN_ADMIN(4);

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(BpmUserTaskAssignEmptyHandlerTypeEnum::getType).toArray(Integer[]::new);

    /**
     * 处理类型值
     */
    private final Integer type;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }
}
