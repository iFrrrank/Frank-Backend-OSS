package com.frank.cloud.module.hrm.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@Schema(description = "管理后台 - HRM 员工端绩效评分阶段驳回 Request VO")
@Data
@Accessors(chain = true)
public class HrmPortalPerformanceReviewRejectReqVO {

    @Schema(description = "员工绩效考核 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "员工绩效考核不能为空")
    private Long assessmentId;

    @Schema(description = "评分阶段 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "2048")
    @NotNull(message = "当前评分阶段不能为空")
    private Long reviewStageId;

    @Schema(description = "绩效评审驳回原因", requiredMode = Schema.RequiredMode.REQUIRED, example = "评分依据不完整，请补充说明")
    @NotBlank(message = "驳回原因不能为空")
    @Size(max = 1000, message = "驳回原因不能超过 1000 个字符")
    private String reason;
}
