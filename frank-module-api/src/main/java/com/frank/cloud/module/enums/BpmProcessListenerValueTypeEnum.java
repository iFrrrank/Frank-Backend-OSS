package com.frank.cloud.module.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * BPM 流程监听器的值类型
 */
@Getter
@AllArgsConstructor
public enum BpmProcessListenerValueTypeEnum {

    /**
     * Java 类
     */
    CLASS("class", "Java 类"),

    /**
     * 代理表达式
     */
    DELEGATE_EXPRESSION("delegateExpression", "代理表达式"),

    /**
     * 表达式
     */
    EXPRESSION("expression", "表达式");

    /**
     * 流程监听器的值类型
     */
    private final String type;

    /**
     * 流程监听器的值类型名
     */
    private final String name;
}
