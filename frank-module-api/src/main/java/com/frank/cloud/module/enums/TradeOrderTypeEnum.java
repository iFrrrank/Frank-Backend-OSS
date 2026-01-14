package com.frank.cloud.module.enums;

import cn.hutool.core.util.ObjectUtil;
import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

/**
 * 交易订单类型枚举
 */
@RequiredArgsConstructor
@Getter
public enum TradeOrderTypeEnum implements ArrayValuable<Integer> {

    /**
     * 普通订单
     */
    NORMAL(0, "普通订单"),

    /**
     * 秒杀订单
     */
    SECKILL(1, "秒杀订单"),

    /**
     * 砍价订单
     */
    BARGAIN(2, "砍价订单"),

    /**
     * 拼团订单
     */
    COMBINATION(3, "拼团订单"),

    /**
     * 积分商城
     */
    POINT(4, "积分商城");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(TradeOrderTypeEnum::getType).toArray(Integer[]::new);

    /**
     * 交易订单类型值
     */
    private final Integer type;

    /**
     * 交易订单类型名
     */
    private final String name;

    public static boolean isNormal(Integer type) {
        return ObjectUtil.equal(type, NORMAL.getType());
    }

    public static boolean isSeckill(Integer type) {
        return ObjectUtil.equal(type, SECKILL.getType());
    }

    public static boolean isBargain(Integer type) {
        return ObjectUtil.equal(type, BARGAIN.getType());
    }

    public static boolean isCombination(Integer type) {
        return ObjectUtil.equal(type, COMBINATION.getType());
    }

    public static boolean isPoint(Integer type) {
        return ObjectUtil.equal(type, POINT.getType());
    }

    @Override
    public Integer[] array() {
        return ARRAYS;
    }
}
