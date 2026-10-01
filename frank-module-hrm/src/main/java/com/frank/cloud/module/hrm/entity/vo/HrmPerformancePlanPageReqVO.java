package com.frank.cloud.module.hrm.entity.vo;

import com.frank.cloud.framework.common.pojo.PageParam;
import com.frank.cloud.framework.common.validation.InEnum;
import com.frank.cloud.module.enums.HrmPerformancePlanStatusEnum;
import com.frank.cloud.module.enums.HrmPerformanceStageTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

@Schema(description = "管理后台 - HRM 绩效计划分页 Request VO")
@Data
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
public class HrmPerformancePlanPageReqVO extends PageParam {

    @Schema(description = "绩效计划名称", example = "2026 年第三季度绩效计划")
    private String name;

    @Schema(description = "绩效计划状态", example = "1")
    @InEnum(value = HrmPerformancePlanStatusEnum.class, message = "计划状态必须是 {value}")
    private Integer status;

    @Schema(description = "阶段状态", example = "2")
    @InEnum(value = HrmPerformanceStageTypeEnum.class, message = "阶段状态必须是 {value}")
    private Integer stageType;
}
