package com.frank.cloud.module.hrm.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@Schema(description = "管理后台 - HRM 招聘候选人淘汰 Request VO")
@Data
@Accessors(chain = true)
public class HrmRecruitCandidateUpdateEliminateReqVO {

    @Schema(description = "候选人 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "候选人 Id 不能为空")
    private Long id;

    @Schema(description = "淘汰原因", requiredMode = Schema.RequiredMode.REQUIRED, example = "技能不匹配")
    @NotBlank(message = "淘汰原因不能为空")
    @Size(max = 255, message = "淘汰原因长度不能超过 255 个字符")
    private String eliminate;

    @Schema(description = "备注", example = "二面未通过")
    @Size(max = 255, message = "备注长度不能超过 255 个字符")
    private String remark;
}
