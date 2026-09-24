package com.frank.cloud.module.hrm.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - HRM 员工参保方案更新 Request VO")
@Data
public class HrmInsuranceEmployeeInfoUpdateSchemeReqVO {

    @Schema(description = "员工 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "员工不能为空")
    private Long employeeId;

    @Schema(description = "社保方案 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "社保方案不能为空")
    private Long schemeId;
}
