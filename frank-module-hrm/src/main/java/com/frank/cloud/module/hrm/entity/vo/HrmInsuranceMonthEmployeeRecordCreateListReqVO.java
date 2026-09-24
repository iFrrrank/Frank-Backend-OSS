package com.frank.cloud.module.hrm.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.List;

@Schema(description = "管理后台 - HRM 添加参保人员 Request VO")
@Data
public class HrmInsuranceMonthEmployeeRecordCreateListReqVO {

    @Schema(description = "月度社保表 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "社保表 Id 不能为空")
    private Long monthRecordId;

    @Schema(description = "员工 Id 列表", requiredMode = Schema.RequiredMode.REQUIRED, example = "[1024, 1025]")
    @NotEmpty(message = "员工不能为空")
    private List<@NotNull(message = "员工 Id 不能为空") Long> employeeIds;
}
