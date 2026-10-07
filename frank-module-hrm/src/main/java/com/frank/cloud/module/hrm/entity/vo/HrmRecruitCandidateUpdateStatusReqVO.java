package com.frank.cloud.module.hrm.entity.vo;

import com.frank.cloud.framework.common.validation.InEnum;
import com.frank.cloud.module.enums.HrmRecruitCandidateStatusEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - HRM 招聘候选人状态修改 Request VO")
@Data
@Accessors(chain = true)
public class HrmRecruitCandidateUpdateStatusReqVO {

    @Schema(description = "候选人 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "候选人 Id 不能为空")
    private Long id;

    @Schema(description = "候选人状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "候选人状态不能为空")
    @InEnum(value = HrmRecruitCandidateStatusEnum.class, message = "候选人状态必须是 {value}")
    private Integer status;
}
