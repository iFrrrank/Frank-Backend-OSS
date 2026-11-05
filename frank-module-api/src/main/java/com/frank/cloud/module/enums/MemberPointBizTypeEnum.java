package com.frank.cloud.module.enums;

import cn.hutool.core.util.EnumUtil;
import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Objects;

/**
 * 会员积分的业务类型枚举
 */
@AllArgsConstructor
@Getter
public enum MemberPointBizTypeEnum implements ArrayValuable<Integer> {

    /**
     * 签到
     */
    SIGN(1, "签到", "签到获取 {} 积分", true),

    /**
     * 管理员修改
     */
    ADMIN(2, "管理员修改", "管理员修改 {} 积分", true),

    /**
     * 订单积分抵扣
     * 下单时，扣减积分
     */
    ORDER_USE(11, "订单积分抵扣", "下单使用 {} 积分", false),

    /**
     * 订单积分抵扣（整单取消）
     * ORDER_USE 的取消
     */
    ORDER_USE_CANCEL(12, "订单积分抵扣（整单取消）", "订单取消，退还 {} 积分", true),

    /**
     * 订单积分抵扣（单个退款）
     * ORDER_USE 的取消
     */
    ORDER_USE_CANCEL_ITEM(13, "订单积分抵扣（单个退款）", "订单退款，退还 {} 积分", true),

    /**
     * 订单积分奖励
     * 支付订单时，赠送积分
     */
    ORDER_GIVE(21, "订单积分奖励", "下单获取 {} 积分", true),

    /**
     * 订单积分奖励（整单取消）
     * ORDER_GIVE 的取消
     */
    ORDER_GIVE_CANCEL(22, "订单积分奖励（整单取消）", "订单取消，退还 {} 积分", false),

    /**
     * 订单积分奖励（单个退款）
     * ORDER_GIVE 的取消
     */
    ORDER_GIVE_CANCEL_ITEM(23, "订单积分奖励（单个退款）", "订单退款，扣除赠送的 {} 积分", false);

    /**
     * 会员积分的业务类型值
     */
    private final Integer type;

    /**
     * 会员积分的业务类型名称
     */
    private final String name;

    /**
     * 会员积分的业务类型描述
     */
    private final String description;

    /**
     * 是否为扣减积分
     */
    private final boolean add;

    public static MemberPointBizTypeEnum getByType(Integer type) {
        return EnumUtil.getBy(MemberPointBizTypeEnum.class, e -> Objects.equals(type, e.getType()));
    }

    @Override
    public Integer[] array() {
        return new Integer[0];
    }
}
