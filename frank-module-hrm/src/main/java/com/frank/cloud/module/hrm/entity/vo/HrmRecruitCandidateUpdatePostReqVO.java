package com.frank.cloud.module.hrm.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - HRM 招聘候选人职位修改 Request VO")
@Data
@Accessors(chain = true)
public class HrmRecruitCandidateUpdatePostReqVO {

    @Schema(description = "候选人 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "候选人 Id 不能为空")
    private Long id;

    @Schema(description = "职位编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "2048")
    @NotNull(message = "职位编号不能为空")
    private Long postId;
}
