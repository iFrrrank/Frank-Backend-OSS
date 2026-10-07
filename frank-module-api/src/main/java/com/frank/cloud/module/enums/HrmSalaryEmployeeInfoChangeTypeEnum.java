package com.frank.cloud.module.enums;

import cn.hutool.core.util.ArrayUtil;
import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * HRM 员工薪资信息变更类型枚举
 */
@Getter
@AllArgsConstructor
public enum HrmSalaryEmployeeInfoChangeTypeEnum implements ArrayValuable<Integer> {

    /**
     * 未定薪
     */
    UNSET(0, "未定薪"),

    /**
     * 已定薪
     */
    SET(1, "已定薪"),

    /**
     * 已调薪
     */
    ADJUSTED(2, "已调薪");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(HrmSalaryEmployeeInfoChangeTypeEnum::getType).toArray(Integer[]::new);

    /**
     * 类型
     */
    private final Integer type;

    /**
     * 名称
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }

    public static HrmSalaryEmployeeInfoChangeTypeEnum valueOf(Integer type) {
        return ArrayUtil.firstMatch(item -> item.getType().equals(type), values());
    }
}
