package com.frank.cloud.module.hrm.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.List;

@Schema(description = "管理后台 - HRM 员工停止参保 Request VO")
@Data
public class HrmInsuranceMonthEmployeeRecordStopListReqVO {

    @Schema(description = "员工月度社保记录 Id 列表", requiredMode = Schema.RequiredMode.REQUIRED, example = "[1024, 1025]")
    @NotEmpty(message = "员工社保记录不能为空")
    private List<@NotNull(message = "员工社保记录 Id 不能为空") Long> ids;
}
