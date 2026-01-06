package com.frank.cloud.module.enums;

import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * 优惠劵模板的有限期类型的枚举
 */
@AllArgsConstructor
@Getter
public enum CouponTemplateValidityTypeEnum implements ArrayValuable<Integer> {

    /**
     * 固定日期
     */
    DATE(1, "固定日期"),

    /**
     * 领取之后
     */
    TERM(2, "领取之后");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(CouponTemplateValidityTypeEnum::getType).toArray(Integer[]::new);

    /**
     * 有限期值
     */
    private final Integer type;

    /**
     * 有限期名
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }
}
