package com.frank.cloud.module.enums;

import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * 营销类型枚举
 */
@Getter
@AllArgsConstructor
public enum PromotionTypeEnum implements ArrayValuable<Integer> {

    /**
     * 秒杀活动
     */
    SECKILL_ACTIVITY(1, "秒杀活动"),

    /**
     * 砍价活动
     */
    BARGAIN_ACTIVITY(2, "砍价活动"),

    /**
     * 拼团活动
     */
    COMBINATION_ACTIVITY(3, "拼团活动"),

    /**
     * 限时折扣
     */
    DISCOUNT_ACTIVITY(4, "限时折扣"),

    /**
     * 满减送
     */
    REWARD_ACTIVITY(5, "满减送"),

    /**
     * 会员折扣
     */
    MEMBER_LEVEL(6, "会员折扣"),

    /**
     * 优惠劵
     */
    COUPON(7, "优惠劵"),

    /**
     * 积分
     */
    POINT(8, "积分");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(PromotionTypeEnum::getType).toArray(Integer[]::new);

    /**
     * 类型值
     */
    private final Integer type;

    /**
     * 类型名
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }
}
