package com.frank.cloud.module.hrm.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - HRM 薪资项更新显示状态 Request VO")
@Data
@Accessors(chain = true)
public class HrmSalaryOptionUpdateVisibleReqVO {

    @Schema(description = "薪资项编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "薪资项编号不能为空")
    private Long id;

    @Schema(description = "是否显示", requiredMode = Schema.RequiredMode.REQUIRED, example = "true")
    @NotNull(message = "显示状态不能为空")
    private Boolean visible;
}
