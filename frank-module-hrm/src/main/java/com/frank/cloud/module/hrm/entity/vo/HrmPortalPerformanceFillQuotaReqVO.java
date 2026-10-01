package com.frank.cloud.module.hrm.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.util.List;

@Schema(description = "管理后台 - HRM 员工端绩效指标填写 Request VO")
@Data
public class HrmPortalPerformanceFillQuotaReqVO {

    @Schema(description = "员工绩效考核 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "员工绩效考核不能为空")
    private Long assessmentId;

    @Schema(description = "指标列表")
    @Valid
    private List<HrmPortalPerformanceQuotaSaveReqVO> quotas;
}
