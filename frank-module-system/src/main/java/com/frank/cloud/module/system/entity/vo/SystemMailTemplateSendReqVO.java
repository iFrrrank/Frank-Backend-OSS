package com.frank.cloud.module.system.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.Map;

@Schema(description = "管理后台 - 邮件发送 Req VO")
@Data
public class SystemMailTemplateSendReqVO {

    @Schema(description = "接收邮箱", requiredMode = Schema.RequiredMode.REQUIRED, example = "frank@frank.tech.cn")
    @NotEmpty(message = "接收邮箱不能为空")
    private String mail;

    @Schema(description = "邮件模板编码", requiredMode = Schema.RequiredMode.REQUIRED, example = "test")
    @NotNull(message = "模板编码不能为空")
    private String templateCode;

    @Schema(description = "邮件模板参数")
    private Map<String, Object> templateParams;
}
