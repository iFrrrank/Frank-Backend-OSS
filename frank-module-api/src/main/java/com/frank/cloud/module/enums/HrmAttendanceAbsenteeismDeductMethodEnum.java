package com.frank.cloud.module.enums;

import cn.hutool.core.util.ArrayUtil;
import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * HRM 考勤旷工扣款方式
 */
@Getter
@AllArgsConstructor
public enum HrmAttendanceAbsenteeismDeductMethodEnum implements ArrayValuable<Integer> {

    /**
     * 按旷工天数扣款
     */
    BY_DAY(1, "按旷工天数扣款");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(HrmAttendanceAbsenteeismDeductMethodEnum::getMethod).toArray(Integer[]::new);

    /**
     * 旷工扣款方式
     */
    private final Integer method;

    /**
     * 旷工扣款名称
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }

    public static HrmAttendanceAbsenteeismDeductMethodEnum valueOf(Integer method) {
        return ArrayUtil.firstMatch(item -> item.getMethod().equals(method), values());
    }
}
