package com.frank.cloud.framework.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 文档地址
 */
@Getter
@AllArgsConstructor
public enum DocumentEnum {

    DOCUMENT("https://frank.tech.cn", "技术文档"),
    REDIS_INSTALL("https://redis.io/", "Redis 安装文档");

    private final String url;
    private final String memo;
}
