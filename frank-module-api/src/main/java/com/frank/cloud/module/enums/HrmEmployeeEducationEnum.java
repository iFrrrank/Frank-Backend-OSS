package com.frank.cloud.module.enums;

import cn.hutool.core.util.ArrayUtil;
import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * HRM 员工学历枚举
 */
@Getter
@AllArgsConstructor
public enum HrmEmployeeEducationEnum implements ArrayValuable<Integer> {

    /**
     * 小学
     */
    PRIMARY_SCHOOL(1, "小学"),

    /**
     * 初中
     */
    JUNIOR_HIGH_SCHOOL(2, "初中"),

    /**
     * 中专
     */
    SECONDARY_TECHNICAL_SCHOOL(3, "中专"),

    /**
     * 中职
     */
    SECONDARY_VOCATIONAL_SCHOOL(4, "中职"),

    /**
     * 技校
     */
    TECHNICAL_SCHOOL(5, "技校"),

    /**
     * 高中
     */
    HIGH_SCHOOL(6, "高中"),

    /**
     * 大专
     */
    COLLEGE(7, "大专"),

    /**
     * 本科
     */
    BACHELOR(8, "本科"),

    /**
     * 硕士
     */
    MASTER(9, "硕士"),

    /**
     * 博士
     */
    DOCTOR(10, "博士"),

    /**
     * 博士后
     */
    POSTDOCTORAL(11, "博士后"),

    /**
     * 其他
     */
    OTHER(12, "其他");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(HrmEmployeeEducationEnum::getEducation).toArray(Integer[]::new);

    /**
     * 学历
     */
    private final Integer education;

    /**
     * 名字
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }

    public static HrmEmployeeEducationEnum valueOf(Integer education) {
        return ArrayUtil.firstMatch(item -> item.getEducation().equals(education), values());
    }
}
