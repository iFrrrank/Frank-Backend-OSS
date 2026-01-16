package com.frank.cloud.module.enums;

import cn.hutool.core.util.ArrayUtil;
import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * BPM 当子流程发起人为空时类型枚举
 */
@Getter
@AllArgsConstructor
public enum BpmChildProcessStartUserEmptyTypeEnum implements ArrayValuable<Integer> {

    /**
     * 同主流程发起人
     */
    MAIN_PROCESS_START_USER(1, "同主流程发起人"),

    /**
     * 子流程管理员
     */
    CHILD_PROCESS_ADMIN(2, "子流程管理员"),

    /**
     * 主流程管理员
     */
    MAIN_PROCESS_ADMIN(3, "主流程管理员");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(BpmChildProcessStartUserEmptyTypeEnum::getType).toArray(Integer[]::new);
    /**
     * 类型值
     */
    private final Integer type;
    /**
     * 类型名
     */
    private final String name;

    public static BpmChildProcessStartUserEmptyTypeEnum typeOf(Integer type) {
        return ArrayUtil.firstMatch(item -> item.getType().equals(type), values());
    }

    @Override
    public Integer[] array() {
        return ARRAYS;
    }
}
