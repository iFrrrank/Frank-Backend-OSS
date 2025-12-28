package com.frank.cloud.module.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * API 异常数据的处理状态
 */
@AllArgsConstructor
@Getter
public enum ApiErrorLogProcessStatusEnum {

    /**
     * 未处理
     */
    INIT(0, "未处理"),

    /**
     * 已处理
     */
    DONE(1, "已处理"),

    /**
     * 已忽略
     */
    IGNORE(2, "已忽略");

    /**
     * 状态
     */
    private final Integer status;

    /**
     * 资源类型名
     */
    private final String name;
}
