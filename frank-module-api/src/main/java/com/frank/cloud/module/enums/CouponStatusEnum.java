package com.frank.cloud.module.enums;

import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * 优惠劵状态枚举
 */
@AllArgsConstructor
@Getter
public enum CouponStatusEnum implements ArrayValuable<Integer> {

    /**
     * 未使用
     */
    UNUSED(1, "未使用"),

    /**
     * 已使用
     */
    USED(2, "已使用"),

    /**
     * 已过期
     */
    EXPIRE(3, "已过期");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(CouponStatusEnum::getStatus).toArray(Integer[]::new);

    /**
     * 优惠劵状态值
     */
    private final Integer status;

    /**
     * 优惠劵状态名
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }
}
