package com.frank.cloud.module.hrm.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.util.List;

@Schema(description = "管理后台 - HRM 工资表薪资项节点 Response VO")
@Data
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
public class HrmSalaryOptionNodeRespVO extends HrmSalaryOptionRespVO {

    @Schema(description = "子薪资项")
    private List<HrmSalaryOptionNodeRespVO> children;
}
