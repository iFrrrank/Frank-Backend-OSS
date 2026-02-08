package com.frank.cloud.module.system.framework.sms.core.client.dto;

import com.frank.cloud.module.system.framework.sms.core.enums.SystemSmsTemplateAuditStatusEnum;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 短信模板 Response DTO
 */
@Data
@Accessors(chain = true)
public class SystemSmsTemplateRespDTO {

    /**
     * 短信模板 Id
     */
    private String id;

    /**
     * 短信内容
     */
    private String content;

    /**
     * 审核状态
     * 枚举 {@link SystemSmsTemplateAuditStatusEnum}
     */
    private Integer auditStatus;

    /**
     * 审核未通过的理由
     */
    private String auditReason;
}
