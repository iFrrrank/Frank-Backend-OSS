package com.frank.cloud.module.fms.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@Schema(description = "管理后台 - FMS 常用摘要保存 Request VO")
@Data
@Accessors(chain = true)
public class FmsDigestSaveReqVO {

    @Schema(description = "常用摘要编号", example = "1024")
    private Long id;

    @Schema(description = "账套 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "账套 Id 不能为空")
    private Long accountSetId;

    @Schema(description = "摘要内容", requiredMode = Schema.RequiredMode.REQUIRED, example = "购买办公用品")
    @NotBlank(message = "摘要内容不能为空")
    @Size(max = 500, message = "摘要内容长度不能超过 500 个字符")
    private String content;
}
