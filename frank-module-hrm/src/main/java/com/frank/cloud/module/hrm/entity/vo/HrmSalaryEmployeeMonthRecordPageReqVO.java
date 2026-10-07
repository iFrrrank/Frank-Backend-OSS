package com.frank.cloud.module.hrm.entity.vo;

import com.frank.cloud.framework.common.pojo.PageParam;
import com.frank.cloud.framework.common.validation.InEnum;
import com.frank.cloud.module.enums.HrmSalaryMonthRecordStatusEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - HRM 员工月度工资分页 Request VO")
@Data
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
public class HrmSalaryEmployeeMonthRecordPageReqVO extends PageParam {

    @Schema(description = "员工 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "员工 Id 不能为空")
    private Long employeeId;

    @Schema(description = "月度工资表状态", example = "10")
    @InEnum(value = HrmSalaryMonthRecordStatusEnum.class, message = "月度工资表状态必须是 {value}")
    private Integer monthRecordStatus;
}
