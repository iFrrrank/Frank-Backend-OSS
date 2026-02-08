package com.frank.cloud.module.system.entity.vo;

import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.validation.InEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - 站内信模版创建/修改 Request VO")
@Data
public class SystemNotifyTemplateSaveReqVO {

    @Schema(description = "站内信模版 Id", example = "1024")
    private Long id;

    @Schema(description = "站内信模版名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "测试模版")
    @NotEmpty(message = "站内信模版名称不能为空")
    private String name;

    @Schema(description = "站内信模版编码", requiredMode = Schema.RequiredMode.REQUIRED, example = "SEND_TEST")
    @NotNull(message = "站内信模版编码不能为空")
    private String code;

    @Schema(description = "站内信模版类型，对应 system_notify_template_type 字典", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "站内信模版类型不能为空")
    private Integer type;

    @Schema(description = "发送人名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "frank")
    @NotEmpty(message = "发送人名称不能为空")
    private String nickname;

    @Schema(description = "站内信模版内容", requiredMode = Schema.RequiredMode.REQUIRED, example = "明天不用上班了")
    @NotEmpty(message = "模版内容不能为空")
    private String content;

    @Schema(description = "站内信状态，参见 CommonStatusEnum 枚举", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "站内信状态不能为空")
    @InEnum(value = CommonStatusEnum.class, message = "状态必须是 {value}")
    private Integer status;

    @Schema(description = "备注", example = "这是一个备注")
    private String remark;
}
