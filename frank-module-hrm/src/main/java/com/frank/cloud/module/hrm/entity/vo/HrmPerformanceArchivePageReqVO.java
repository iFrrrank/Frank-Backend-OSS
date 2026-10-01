package com.frank.cloud.module.hrm.entity.vo;

import com.frank.cloud.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.util.List;

@Schema(description = "管理后台 - HRM 绩效归档分页 Request VO")
@Data
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
public class HrmPerformanceArchivePageReqVO extends PageParam {

    @Schema(description = "绩效计划 Id", example = "1024")
    private Long planId;

    @Schema(description = "员工 Id", example = "2048")
    private Long employeeId;

    @Schema(description = "员工编号列表", example = "[2048, 2049]")
    private List<Long> employeeIds;
}
