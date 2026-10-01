package com.frank.cloud.module.hrm.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

@Schema(description = "管理后台 - HRM 员工端绩效评分试算 Response VO")
@Data
@Accessors(chain = true)
public class HrmPortalPerformanceScorePreviewRespVO {

    @Schema(description = "阶段得分")
    private BigDecimal stageScore;

    @Schema(description = "阶段结果等级")
    private String stageResultLevel;

    @Schema(description = "当前累计得分")
    private BigDecimal cumulativeScore;

    @Schema(description = "当前累计结果等级；全部评分阶段完成时返回")
    private String cumulativeResultLevel;
}
