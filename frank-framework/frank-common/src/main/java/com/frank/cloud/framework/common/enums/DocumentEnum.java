package com.frank.cloud.framework.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 文档地址
 */
@Getter
@AllArgsConstructor
public enum DocumentEnum {

    DOCUMENT_ENUM("https://frank.tech.cn", "技术文档");

    private final String url;
    private final String memo;
}
