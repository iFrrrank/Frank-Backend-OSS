package com.frank.cloud.module.enums;

import cn.hutool.core.util.ArrayUtil;
import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * HRM 员工状态页签枚举
 */
@Getter
@AllArgsConstructor
public enum HrmEmployeeStatusTabEnum implements ArrayValuable<Integer> {

    /**
     * 正式
     */
    REGULAR(HrmEmployeeStatusEnum.REGULAR.getStatus(), "正式"),

    /**
     * 试用
     */
    PROBATION(HrmEmployeeStatusEnum.PROBATION.getStatus(), "试用"),

    /**
     * 实习
     */
    INTERN(HrmEmployeeStatusEnum.INTERN.getStatus(), "实习"),

    /**
     * 兼职
     */
    PART_TIME(HrmEmployeeStatusEnum.PART_TIME.getStatus(), "兼职"),

    /**
     * 劳务
     */
    LABOR(HrmEmployeeStatusEnum.LABOR.getStatus(), "劳务"),

    /**
     * 顾问
     */
    CONSULTANT(HrmEmployeeStatusEnum.CONSULTANT.getStatus(), "顾问"),

    /**
     * 返聘
     */
    REHIRE(HrmEmployeeStatusEnum.REHIRE.getStatus(), "返聘"),

    /**
     * 外包
     */
    OUTSOURCE(HrmEmployeeStatusEnum.OUTSOURCE.getStatus(), "外包"),

    /**
     * 在职
     */
    ACTIVE(11, "在职"),

    /**
     * 全职
     */
    FULL_TIME(12, "全职"),

    /**
     * 待入职
     */
    PENDING_ENTRY(13, "待入职"),

    /**
     * 待离职
     */
    PENDING_LEAVE(14, "待离职"),

    /**
     * 已离职
     */
    LEFT(15, "已离职");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(HrmEmployeeStatusTabEnum::getStatus).toArray(Integer[]::new);

    /**
     * 状态页签
     */
    private final Integer status;

    /**
     * 名字
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }

    public static HrmEmployeeStatusTabEnum valueOf(Integer status) {
        return ArrayUtil.firstMatch(item -> item.getStatus().equals(status), values());
    }
}
