package com.frank.cloud.module.system.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 短信渠道精简 Response VO")
@Data
public class SystemSmsChannelSimpleRespVO {

    @Schema(description = "短信渠道 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;

    @Schema(description = "短信签名", requiredMode = Schema.RequiredMode.REQUIRED, example = "Frank")
    private String signature;

    @Schema(description = "短信渠道编码，参见 SystemSmsChannelEnum 枚举类", requiredMode = Schema.RequiredMode.REQUIRED, example = "ALIYUN")
    private String code;
}
