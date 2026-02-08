package com.frank.cloud.module.system.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.Map;

@Schema(description = "管理后台 - 短信模板的发送 Request VO")
@Data
public class SystemSmsTemplateSendReqVO {

    @Schema(description = "手机号", requiredMode = Schema.RequiredMode.REQUIRED, example = "18899997777")
    @NotNull(message = "手机号不能为空")
    private String mobile;

    @Schema(description = "短信模板编码", requiredMode = Schema.RequiredMode.REQUIRED, example = "test")
    @NotNull(message = "模板编码不能为空")
    private String templateCode;

    @Schema(description = "短信模板参数")
    private Map<String, Object> templateParams;
}
