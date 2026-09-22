package com.frank.cloud.module.hrm.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - HRM 员工实际班次 Response VO")
@Data
@Accessors(chain = true)
public class HrmAttendanceClockShiftRespVO {

    @Schema(description = "上班时间")
    private LocalDateTime startTime;

    @Schema(description = "下班时间")
    private LocalDateTime endTime;

    @Schema(description = "上班打卡开始时间")
    private LocalDateTime clockInStartTime;

    @Schema(description = "上班打卡结束时间")
    private LocalDateTime clockInEndTime;

    @Schema(description = "下班打卡开始时间")
    private LocalDateTime clockOutStartTime;

    @Schema(description = "下班打卡结束时间")
    private LocalDateTime clockOutEndTime;
}
