package com.frank.cloud.module.hrm.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.util.List;

@Schema(description = "管理后台 - HRM 员工工资项修改 Request VO")
@Data
@Accessors(chain = true)
public class HrmSalaryMonthEmployeeRecordUpdateReqVO {

    @Schema(description = "员工月度工资记录编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "员工工资记录编号不能为空")
    private Long id;

    @Schema(description = "薪资项值列表")
    @Valid
    private List<HrmSalaryOptionValueVO> optionValues;
}
