package com.frank.cloud.module.enums;

import cn.hutool.core.util.ArrayUtil;
import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * HRM 员工端打卡按钮状态
 */
@Getter
@AllArgsConstructor
public enum HrmAttendanceClockButtonStatusEnum implements ArrayValuable<Integer> {

    /**
     * 未到时间
     */
    NOT_YET(0, "未到时间", false),

    /**
     * 正常打卡
     */
    NORMAL(1, "正常打卡", true),

    /**
     * 更新打卡
     */
    UPDATE(2, "更新打卡", true),

    /**
     * 迟到打卡
     */
    LATE(3, "迟到打卡", true),

    /**
     * 早退打卡
     */
    EARLY(4, "早退打卡", true);

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(HrmAttendanceClockButtonStatusEnum::getStatus).toArray(Integer[]::new);

    /**
     * 状态
     */
    private final Integer status;

    /**
     * 名字
     */
    private final String name;
    /**
     * 是否可以打卡
     */
    private final boolean canClock;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }

    public static HrmAttendanceClockButtonStatusEnum valueOf(Integer status) {
        return ArrayUtil.firstMatch(item -> item.getStatus().equals(status), values());
    }
}
