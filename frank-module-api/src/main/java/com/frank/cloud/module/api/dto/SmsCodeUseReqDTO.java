package com.frank.cloud.module.api.dto;

import com.frank.cloud.framework.common.validation.InEnum;
import com.frank.cloud.framework.common.validation.Mobile;
import com.frank.cloud.module.enums.SmsSceneEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

@Schema(description = "RPC 服务 - 短信验证码的使用 Request DTO")
@Data
public class SmsCodeUseReqDTO {

    @Schema(description = "手机号", requiredMode = Schema.RequiredMode.REQUIRED, example = "18899997777")
    @Mobile
    @NotEmpty(message = "手机号不能为空")
    private String mobile;

    @Schema(description = "发送场景", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "发送场景不能为空")
    @InEnum(SmsSceneEnum.class)
    private Integer scene;

    @Schema(description = "验证码", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotEmpty(message = "验证码")
    private String code;

    @Schema(description = "发送 IP", requiredMode = Schema.RequiredMode.REQUIRED, example = "192.168.1.1")
    @NotEmpty(message = "使用 IP 不能为空")
    private String usedIp;
}

