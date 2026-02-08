package com.frank.cloud.module.system.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - 短信模板创建/修改 Request VO")
@Data
public class SystemSmsTemplateSaveReqVO {

    @Schema(description = "短信模板 Id", example = "1024")
    private Long id;

    @Schema(description = "短信类型，参见 SmsTemplateTypeEnum 枚举类", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "短信类型不能为空")
    private Integer type;

    @Schema(description = "开启状态，参见 CommonStatusEnum 枚举类", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "开启状态不能为空")
    private Integer status;

    @Schema(description = "短信模板编码", requiredMode = Schema.RequiredMode.REQUIRED, example = "test")
    @NotNull(message = "短信模板编码不能为空")
    private String code;

    @Schema(description = "短信模板名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "frank")
    @NotNull(message = "短信模板名称不能为空")
    private String name;

    @Schema(description = "短信模板内容", requiredMode = Schema.RequiredMode.REQUIRED, example = "你好，{name}。")
    @NotNull(message = "短信模板内容不能为空")
    private String content;

    @Schema(description = "备注", example = "这是一个备注")
    private String remark;

    @Schema(description = "短信 API 的模板编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "短信 API 的模板编号不能为空")
    private String apiTemplateId;

    @Schema(description = "短信渠道编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "10")
    @NotNull(message = "短信渠道编号不能为空")
    private Long channelId;
}
