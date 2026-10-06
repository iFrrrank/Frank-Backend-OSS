package com.frank.cloud.module.hrm.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

@Schema(description = "管理后台 - HRM 员工绩效指标评分明细 Response VO")
@Data
@Accessors(chain = true)
public class HrmPerformanceAssessmentQuotaScoreRespVO {

    @Schema(description = "Id")
    private Long id;

    @Schema(description = "员工评分阶段 Id")
    private Long assessmentStageId;

    @Schema(description = "员工绩效指标 Id")
    private Long assessmentQuotaId;

    @Schema(description = "得分")
    private BigDecimal score;

    @Schema(description = "说明")
    private String comment;
}
