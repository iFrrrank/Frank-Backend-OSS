package com.frank.cloud.module.enums;

import cn.hutool.core.util.ArrayUtil;
import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * HRM 绩效申诉记录处理状态枚举
 */
@Getter
@AllArgsConstructor
public enum HrmPerformanceAppealRecordStatusEnum implements ArrayValuable<Integer> {

    /**
     * 未处理
     */
    NOT_PROCESSED(0, "未处理"),

    /**
     * 已处理
     */
    PROCESSED(1, "已处理");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(HrmPerformanceAppealRecordStatusEnum::getStatus).toArray(Integer[]::new);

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

    public static HrmPerformanceAppealRecordStatusEnum valueOf(Integer status) {
        return ArrayUtil.firstMatch(item -> item.getStatus().equals(status), values());
    }
}
