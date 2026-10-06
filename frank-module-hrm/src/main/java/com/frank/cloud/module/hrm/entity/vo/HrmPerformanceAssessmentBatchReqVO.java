package com.frank.cloud.module.hrm.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.List;

@Schema(description = "管理后台 - HRM 绩效计划增删员工 Request VO")
@Data
@Accessors(chain = true)
public class HrmPerformanceAssessmentBatchReqVO {

    @Schema(description = "绩效计划 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "绩效计划不能为空")
    private Long planId;

    @Schema(description = "员工 Ids", requiredMode = Schema.RequiredMode.REQUIRED, example = "[1024, 2048]")
    @NotEmpty(message = "员工不能为空")
    private List<Long> employeeIds;
}
