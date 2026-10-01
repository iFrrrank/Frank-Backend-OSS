package com.frank.cloud.module.hrm.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

@Schema(description = "管理后台 - HRM 员工绩效维度 Response VO")
@Data
@Accessors(chain = true)
public class HrmPerformanceAssessmentDimensionRespVO {

    @Schema(description = "维度 Id")
    private Long id;

    @Schema(description = "员工绩效考核 Id")
    private Long assessmentId;

    @Schema(description = "维度名称")
    private String name;

    @Schema(description = "指标类型")
    private Integer quotaType;

    @Schema(description = "维度权重")
    private BigDecimal weight;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "是否允许编辑")
    private Boolean allowEdit;

    @Schema(description = "排序")
    private Integer sort;
}
