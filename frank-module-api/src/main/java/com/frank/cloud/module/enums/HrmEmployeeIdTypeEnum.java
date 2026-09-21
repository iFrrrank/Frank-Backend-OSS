package com.frank.cloud.module.enums;

import cn.hutool.core.util.ArrayUtil;
import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * HRM 员工证件类型枚举
 */
@Getter
@AllArgsConstructor
public enum HrmEmployeeIdTypeEnum implements ArrayValuable<Integer> {

    /**
     * 身份证
     */
    ID_CARD(1, "身份证"),

    /**
     * 港澳通行证
     */
    HONG_KONG_MACAO_PASS(2, "港澳通行证"),

    /**
     * 台湾通行证
     */
    TAIWAN_PASS(3, "台湾通行证"),

    /**
     * 护照
     */
    PASSPORT(4, "护照"),

    /**
     * 其他
     */
    OTHER(5, "其他");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(HrmEmployeeIdTypeEnum::getType).toArray(Integer[]::new);

    /**
     * 类型
     */
    private final Integer type;

    /**
     * 名字
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }

    public static HrmEmployeeIdTypeEnum valueOf(Integer type) {
        return ArrayUtil.firstMatch(item -> item.getType().equals(type), values());
    }
}
