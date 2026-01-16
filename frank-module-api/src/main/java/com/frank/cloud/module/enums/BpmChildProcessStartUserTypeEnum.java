package com.frank.cloud.module.enums;

import cn.hutool.core.util.ArrayUtil;
import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * BPM 子流程发起人类型枚举
 */
@Getter
@AllArgsConstructor
public enum BpmChildProcessStartUserTypeEnum implements ArrayValuable<Integer> {

    /**
     * 同主流程发起人
     */
    MAIN_PROCESS_START_USER(1, "同主流程发起人"),

    /**
     * 表单
     */
    FROM_FORM(2, "表单");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(BpmChildProcessStartUserTypeEnum::getType).toArray(Integer[]::new);
    /**
     * 子流程发起人类型值
     */
    private final Integer type;
    /**
     * 子流程发起人类型名
     */
    private final String name;

    public static BpmChildProcessStartUserTypeEnum typeOf(Integer type) {
        return ArrayUtil.firstMatch(item -> item.getType().equals(type), values());
    }

    @Override
    public Integer[] array() {
        return ARRAYS;
    }
}
