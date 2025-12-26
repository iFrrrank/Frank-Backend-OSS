package com.frank.cloud.module.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Objects;

/**
 * 渠道的退款状态枚举
 */
@Getter
@AllArgsConstructor
public enum PayRefundStatusEnum {

    /**
     * 未退款
     */
    WAITING(0, "未退款"),

    /**
     * 退款成功
     */
    SUCCESS(10, "退款成功"),

    /**
     * 退款失败
     */
    FAILURE(20, "退款失败");

    private final Integer status;
    private final String name;

    public static boolean isSuccess(Integer status) {
        return Objects.equals(status, SUCCESS.getStatus());
    }

    public static boolean isFailure(Integer status) {
        return Objects.equals(status, FAILURE.getStatus());
    }
}
