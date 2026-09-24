package com.frank.cloud.module.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * HRM 考勤结果枚举
 */
@Getter
@AllArgsConstructor
public enum HrmAttendanceResultEnum {

    /**
     * 未排班
     */
    NOT_SCHEDULED("未排班"),

    /**
     * 休息
     */
    REST("休息"),

    /**
     * 未到日期
     */
    FUTURE("未到日期"),

    /**
     * 请假
     */
    LEAVE("请假"),

    /**
     * 请假 %s 天
     */
    LEAVE_DAYS("请假 %s 天"),

    /**
     * 旷工
     */
    ABSENTEEISM("旷工"),

    /**
     * 旷工 %s 天
     */
    ABSENTEEISM_DAYS("旷工 %s 天"),

    /**
     * 缺卡 %s 次
     */
    MISS_CARD("缺卡 %s 次"),

    /**
     * 迟到 %s 分钟
     */
    LATE("迟到 %s 分钟"),

    /**
     * 早退 %s 分钟
     */
    EARLY("早退 %s 分钟"),

    /**
     * 待打卡
     */
    PENDING_CLOCK("待打卡"),

    /**
     * 正常
     */
    NORMAL("正常");

    /**
     * 结果格式
     */
    private final String format;

    public String format(Object... args) {
        return String.format(format, args);
    }
}
