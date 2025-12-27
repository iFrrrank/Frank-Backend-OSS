package com.frank.cloud.module.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 支付通知状态枚举
 */
@Getter
@AllArgsConstructor
public enum PayNotifyStatusEnum {

    /**
     * 等待通知
     */
    WAITING(0, "等待通知"),

    /**
     * 通知成功
     */
    SUCCESS(10, "通知成功"),

    /**
     * 通知失败
     * 这里的通知失败指的是多次尝试，彻底失败
     */
    FAILURE(20, "通知失败"),

    /**
     * 请求成功，但是结果失败
     */
    REQUEST_SUCCESS(21, "请求成功，但是结果失败"),

    /**
     * 请求失败
     */
    REQUEST_FAILURE(22, "请求失败");

    /**
     * 支付通知状态
     */
    private final Integer status;

    /**
     * 支付通知名称
     */
    private final String name;
}
