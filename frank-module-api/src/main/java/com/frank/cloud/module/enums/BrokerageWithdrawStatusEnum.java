package com.frank.cloud.module.enums;

import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * 佣金提现状态枚举
 */
@AllArgsConstructor
@Getter
public enum BrokerageWithdrawStatusEnum implements ArrayValuable<Integer> {

    /**
     * 审核中
     */
    AUDITING(0, "审核中"),

    /**
     * 审核通过
     */
    AUDIT_SUCCESS(10, "审核通过"),

    /**
     * 提现成功
     */
    WITHDRAW_SUCCESS(11, "提现成功"),

    /**
     * 审核不通过
     */
    AUDIT_FAIL(20, "审核不通过"),

    /**
     * 提现失败
     */
    WITHDRAW_FAIL(21, "提现失败");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(BrokerageWithdrawStatusEnum::getStatus).toArray(Integer[]::new);

    /**
     * 提现状态值
     */
    private final Integer status;

    /**
     * 提现状态名
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }
}
