package com.frank.cloud.module.enums;

import cn.hutool.core.util.ArrayUtil;
import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * BPM 用户任务拒绝处理类型枚举
 */
@Getter
@AllArgsConstructor
public enum BpmUserTaskRejectHandlerTypeEnum implements ArrayValuable<Integer> {

    /**
     * 终止流程
     */
    FINISH_PROCESS_INSTANCE(1, "终止流程"),

    /**
     * 驳回到指定任务节点
     */
    RETURN_USER_TASK(2, "驳回到指定任务节点");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(BpmUserTaskRejectHandlerTypeEnum::getType).toArray(Integer[]::new);
    /**
     * 拒绝处理类型值
     */
    private final Integer type;
    /**
     * 拒绝处理类型名
     */
    private final String name;

    public static BpmUserTaskRejectHandlerTypeEnum typeOf(Integer type) {
        return ArrayUtil.firstMatch(item -> item.getType().equals(type), values());
    }

    @Override
    public Integer[] array() {
        return ARRAYS;
    }
}
