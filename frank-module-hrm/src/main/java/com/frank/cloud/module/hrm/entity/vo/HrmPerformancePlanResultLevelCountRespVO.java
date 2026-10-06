package com.frank.cloud.module.hrm.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

@Schema(description = "管理后台 - HRM 绩效计划结果等级统计 Response VO")
@Data
@Accessors(chain = true)
public class HrmPerformancePlanResultLevelCountRespVO {

    @Schema(description = "等级名称")
    private String levelName;

    @Schema(description = "数量")
    private Long count;
}
