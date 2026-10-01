package com.frank.cloud.module.hrm.entity.vo;

import com.frank.cloud.framework.common.pojo.PageParam;
import com.frank.cloud.framework.common.validation.InEnum;
import com.frank.cloud.module.enums.HrmPerformanceAssessmentStageStatusEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - HRM 员工端绩效任务分页 Request VO")
@Data
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
public class HrmPortalPerformanceTaskPageReqVO extends PageParam {

    @Schema(description = "绩效计划名称、员工姓名或工号", example = "张三")
    private String search;

    @Schema(description = "阶段处理状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "阶段处理状态不能为空")
    @InEnum(value = HrmPerformanceAssessmentStageStatusEnum.class, message = "阶段处理状态必须是 {value}")
    private Integer stageStatus;
}
