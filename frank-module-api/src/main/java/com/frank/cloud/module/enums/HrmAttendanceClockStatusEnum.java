package com.frank.cloud.module.enums;

import cn.hutool.core.util.ArrayUtil;
import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * HRM 考勤打卡状态
 */
@Getter
@AllArgsConstructor
public enum HrmAttendanceClockStatusEnum implements ArrayValuable<Integer> {

    /**
     * 正常
     */
    NORMAL(0, "正常"),

    /**
     * 迟到
     */
    LATE(1, "迟到"),

    /**
     * 早退
     */
    EARLY(2, "早退"),

    /**
     * 缺卡
     */
    MISS_CARD(3, "缺卡");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(HrmAttendanceClockStatusEnum::getStatus).toArray(Integer[]::new);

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

    public static HrmAttendanceClockStatusEnum valueOf(Integer status) {
        return ArrayUtil.firstMatch(item -> item.getStatus().equals(status), values());
    }
}
