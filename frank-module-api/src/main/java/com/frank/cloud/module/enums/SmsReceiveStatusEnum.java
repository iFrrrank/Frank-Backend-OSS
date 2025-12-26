package com.frank.cloud.module.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 短信的接收状态枚举
 */
@Getter
@AllArgsConstructor
public enum SmsReceiveStatusEnum {

    /**
     * 初始化
     */
    INIT(0),

    /**
     * 接收成功
     */
    SUCCESS(10),

    /**
     * 接收失败
     */
    FAILURE(20);

    private final int status;
}
