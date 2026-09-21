package com.frank.cloud.module.hrm.entity.vo;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.AssertTrue;
import javax.validation.constraints.NotNull;

import static com.frank.cloud.framework.common.util.date.LocalDateTimeUtils.beforeOrEqualNow;

@Schema(description = "管理后台 - HRM 员工再入职 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class HrmEmployeeRehireReqVO extends HrmEmployeeSaveReqVO {

    @Schema(description = "员工 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "员工 Id 不能为空")
    private Long employeeId;

    @AssertTrue(message = "入职时间不能晚于当前时间")
    @JsonIgnore
    public boolean isEntryTimeValid() {
        return getEntryTime() == null || beforeOrEqualNow(getEntryTime());
    }
}
