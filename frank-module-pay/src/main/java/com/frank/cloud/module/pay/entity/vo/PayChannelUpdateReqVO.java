package com.frank.cloud.module.pay.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - 支付渠道 更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PayChannelUpdateReqVO extends PayChannelBaseVO {

    @Schema(description = "商户 Id", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "商户 Id 不能为空")
    private Long id;

    @Schema(description = "渠道配置的 json 字符串")
    @NotBlank(message = "渠道配置不能为空")
    private String config;
}
