package com.frank.cloud.module.hrm.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.util.List;

@Schema(description = "管理后台 - HRM 员工端绩效申诉 Request VO")
@Data
@Accessors(chain = true)
public class HrmPortalPerformanceAppealReqVO {

    @Schema(description = "员工绩效考核 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "员工绩效考核不能为空")
    private Long assessmentId;

    @Schema(description = "申诉原因", requiredMode = Schema.RequiredMode.REQUIRED, example = "实际完成结果与评分依据不一致")
    @NotBlank(message = "申诉原因不能为空")
    @Size(max = 500, message = "申诉原因不能超过 500 个字符")
    private String appealReason;

    @Schema(description = "申诉附件地址列表", example = "[https://example.com/appeal.pdf]")
    private List<String> appealFileUrls;

    @Schema(description = "退回评分节点 Id 列表", requiredMode = Schema.RequiredMode.REQUIRED, example = "[1024, 2048]")
    @NotNull(message = "退回评分节点不能为空")
    private List<Long> reviewStageIds;
}
