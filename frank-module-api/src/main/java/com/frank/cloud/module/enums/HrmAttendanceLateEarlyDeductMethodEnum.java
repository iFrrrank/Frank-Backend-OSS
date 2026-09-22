package com.frank.cloud.module.enums;

import cn.hutool.core.util.ArrayUtil;
import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * HRM 考勤迟到早退扣款方式
 */
@Getter
@AllArgsConstructor
public enum HrmAttendanceLateEarlyDeductMethodEnum implements ArrayValuable<Integer> {

    /**
     * 每月固定扣款
     */
    FIXED_MONTH(1, "每月固定扣款"),

    /**
     * 按分钟扣款
     */
    BY_MINUTE(2, "按分钟扣款"),

    /**
     * 按次数扣款
     */
    BY_COUNT(3, "按次数扣款");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(HrmAttendanceLateEarlyDeductMethodEnum::getMethod).toArray(Integer[]::new);

    /**
     * 扣款方式
     */
    private final Integer method;

    /**
     * 扣款名称
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }

    public static HrmAttendanceLateEarlyDeductMethodEnum valueOf(Integer method) {
        return ArrayUtil.firstMatch(item -> item.getMethod().equals(method), values());
    }
}
