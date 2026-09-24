package com.frank.cloud.module.enums;

import cn.hutool.core.util.ArrayUtil;
import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * HRM 社保月度记录状态枚举
 */
@Getter
@AllArgsConstructor
public enum HrmInsuranceMonthStatusEnum implements ArrayValuable<Integer> {

    /**
     * 未归档
     */
    UNARCHIVED(0, "未归档"),

    /**
     * 已归档
     */
    ARCHIVED(1, "已归档");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(HrmInsuranceMonthStatusEnum::getStatus).toArray(Integer[]::new);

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

    public static HrmInsuranceMonthStatusEnum valueOf(Integer status) {
        return ArrayUtil.firstMatch(item -> item.getStatus().equals(status), values());
    }
}
