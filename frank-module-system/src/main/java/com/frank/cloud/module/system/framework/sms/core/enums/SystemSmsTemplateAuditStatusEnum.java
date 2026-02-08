package com.frank.cloud.module.system.framework.sms.core.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 短信模板的审核状态枚举
 */
@AllArgsConstructor
@Getter
public enum SystemSmsTemplateAuditStatusEnum {

    /**
     * 正在审核中
     */
    CHECKING(1),

    /**
     * 审核成功
     */
    SUCCESS(2),

    /**
     * 审核失败
     */
    FAIL(3);

    private final Integer status;
}
