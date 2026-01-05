package com.frank.cloud.module.enums;

import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * Banner Position 枚举
 */
@AllArgsConstructor
@Getter
public enum BannerPositionEnum implements ArrayValuable<Integer> {

    /**
     * 首页
     */
    HOME_POSITION(1, "首页"),

    /**
     * 秒杀活动页
     */
    SECKILL_POSITION(2, "秒杀活动页"),

    /**
     * 砍价活动页
     */
    COMBINATION_POSITION(3, "砍价活动页"),

    /**
     * 限时折扣页
     */
    DISCOUNT_POSITION(4, "限时折扣页"),

    /**
     * 满减送页
     */
    REWARD_POSITION(5, "满减送页");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(BannerPositionEnum::getPosition).toArray(Integer[]::new);

    /**
     * Banner Position 值
     */
    private final Integer position;

    /**
     * Banner Position 名字
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }
}
