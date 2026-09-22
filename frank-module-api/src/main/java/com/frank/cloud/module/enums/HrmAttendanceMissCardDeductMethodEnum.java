package com.frank.cloud.module.enums;

import cn.hutool.core.util.ArrayUtil;
import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * HRM 考勤缺卡扣款方式
 */
@Getter
@AllArgsConstructor
public enum HrmAttendanceMissCardDeductMethodEnum implements ArrayValuable<Integer> {

    /**
     * 按缺卡次数扣款
     */
    BY_COUNT(1, "按缺卡次数扣款");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(HrmAttendanceMissCardDeductMethodEnum::getMethod).toArray(Integer[]::new);

    /**
     * 缺卡扣款方式
     */
    private final Integer method;

    /**
     * 缺卡扣款名称
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }

    public static HrmAttendanceMissCardDeductMethodEnum valueOf(Integer method) {
        return ArrayUtil.firstMatch(item -> item.getMethod().equals(method), values());
    }
}
