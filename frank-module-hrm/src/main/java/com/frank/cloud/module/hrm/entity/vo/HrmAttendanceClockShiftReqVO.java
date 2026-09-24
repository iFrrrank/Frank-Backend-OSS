package com.frank.cloud.module.hrm.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

import static com.frank.cloud.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - HRM 员工实际班次 Request VO")
@Data
@Accessors(chain = true)
public class HrmAttendanceClockShiftReqVO {

    @Schema(description = "员工 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "员工 Id 不能为空")
    private Long employeeId;

    @Schema(description = "考勤时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "考勤时间不能为空")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime attendanceTime;
}
