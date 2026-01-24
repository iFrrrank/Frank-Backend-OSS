package com.frank.cloud.module.enums;

import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * CRM 客户等级
 */
@Getter
@AllArgsConstructor
public enum CrmCustomerLevelEnum implements ArrayValuable<Integer> {

    /**
     * 重点客户
     */
    IMPORTANT(1, "A（重点客户）"),

    /**
     * 普通客户
     */
    GENERAL(2, "B（普通客户）"),

    /**
     * 非优先客户
     */
    LOW_PRIORITY(3, "C（非优先客户）");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(CrmCustomerLevelEnum::getLevel).toArray(Integer[]::new);

    /**
     * 客户等级状态
     */
    private final Integer level;

    /**
     * 客户等级状态名
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }
}
