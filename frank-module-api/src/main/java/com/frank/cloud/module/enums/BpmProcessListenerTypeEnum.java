package com.frank.cloud.module.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * BPM 流程监听器的类型
 */
@Getter
@AllArgsConstructor
public enum BpmProcessListenerTypeEnum {

    /**
     * 执行监听器
     */
    EXECUTION("execution", "执行监听器"),

    /**
     * 任务执行器
     */
    TASK("task", "任务执行器");

    /**
     * 流程监听器类型值
     */
    private final String type;

    /**
     * 流程监听器类型名
     */
    private final String name;
}
