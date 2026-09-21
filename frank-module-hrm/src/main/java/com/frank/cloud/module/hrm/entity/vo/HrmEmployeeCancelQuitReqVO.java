package com.frank.cloud.module.hrm.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@Schema(description = "管理后台 - HRM 员工取消离职 Request VO")
@Data
public class HrmEmployeeCancelQuitReqVO {

    @Schema(description = "员工 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "员工 Id 不能为空")
    private Long employeeId;

    @Schema(description = "取消原因", requiredMode = Schema.RequiredMode.REQUIRED, example = "员工撤回离职申请")
    @NotBlank(message = "取消原因不能为空")
    @Size(max = 500, message = "取消原因不能超过 500 个字符")
    private String reason;
}
