package com.frank.cloud.module.bpm.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - 流程模型更新状态 Request VO")
@Data
public class BpmModelUpdateStateReqVO {

    @Schema(description = "流程模型 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "流程模型 Id 不能为空")
    private String id;

    @Schema(description = "状态，参见 Flowable SuspensionState 枚举", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "状态不能为空")
    private Integer state;
}
