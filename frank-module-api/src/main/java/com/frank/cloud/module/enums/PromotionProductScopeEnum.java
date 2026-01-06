package com.frank.cloud.module.enums;

import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;
import java.util.Objects;

/**
 * 营销商品范围枚举
 */
@Getter
@AllArgsConstructor
public enum PromotionProductScopeEnum implements ArrayValuable<Integer> {

    /**
     * 全部商品
     */
    ALL(1, "全部商品"),

    /**
     * 指定商品
     */
    SPU(2, "指定商品"),

    /**
     * 指定品类
     */
    CATEGORY(3, "指定品类");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(PromotionProductScopeEnum::getScope).toArray(Integer[]::new);

    /**
     * 营销商品范围值
     */
    private final Integer scope;

    /**
     * 营销商品范围名
     */
    private final String name;

    public static boolean isAll(Integer scope) {
        return Objects.equals(scope, ALL.scope);
    }

    public static boolean isSpu(Integer scope) {
        return Objects.equals(scope, SPU.scope);
    }

    public static boolean isCategory(Integer scope) {
        return Objects.equals(scope, CATEGORY.scope);
    }

    @Override
    public Integer[] array() {
        return ARRAYS;
    }
}
