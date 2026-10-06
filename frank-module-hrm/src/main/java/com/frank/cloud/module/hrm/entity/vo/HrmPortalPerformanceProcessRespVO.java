package com.frank.cloud.module.hrm.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

@Schema(description = "管理后台 - HRM 员工端绩效处理 Response VO")
@Data
@Accessors(chain = true)
public class HrmPortalPerformanceProcessRespVO {

    @Schema(description = "编号")
    private Long id;

    @Schema(description = "下一运行阶段编号")
    private Long nextStageId;
}
