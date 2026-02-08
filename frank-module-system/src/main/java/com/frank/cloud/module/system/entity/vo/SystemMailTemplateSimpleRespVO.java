package com.frank.cloud.module.system.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 邮件模版的精简 Response VO")
@Data
public class SystemMailTemplateSimpleRespVO {

    @Schema(description = "邮件模版 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;

    @Schema(description = "邮件模版名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "测试")
    private String name;
}
