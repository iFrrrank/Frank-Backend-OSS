package com.frank.cloud.module.hrm.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - HRM 招聘候选人渠道修改 Request VO")
@Data
@Accessors(chain = true)
public class HrmRecruitCandidateUpdateChannelReqVO {

    @Schema(description = "候选人 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "候选人 Id 不能为空")
    private Long id;

    @Schema(description = "招聘渠道编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "招聘渠道编号不能为空")
    private Long channelId;
}
