package com.frank.cloud.module.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 短信的发送状态枚举
 */
@Getter
@AllArgsConstructor
public enum SmsSendStatusEnum {

    /**
     * 初始化
     */
    INIT(0),

    /**
     * 发送成功
     */
    SUCCESS(10),

    /**
     * 发送失败
     */
    FAILURE(20),

    /**
     * 忽略，即不发送
     */
    IGNORE(30);

    private final int status;
}
