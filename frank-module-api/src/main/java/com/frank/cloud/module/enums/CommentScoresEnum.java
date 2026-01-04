package com.frank.cloud.module.enums;

import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

@Getter
@AllArgsConstructor
public enum CommentScoresEnum implements ArrayValuable<Integer> {

    /**
     * 1星
     */
    ONE(1, "1星"),

    /**
     * 2星
     */
    TWO(2, "2星"),

    /**
     * 3星
     */
    THREE(3, "3星"),

    /**
     * 4星
     */
    FOUR(4, "4星"),

    /**
     * 5星
     */
    FIVE(5, "5星");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(CommentScoresEnum::getScores).toArray(Integer[]::new);

    /**
     * 星级
     */
    private final Integer scores;

    /**
     * 星级名
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }
}
