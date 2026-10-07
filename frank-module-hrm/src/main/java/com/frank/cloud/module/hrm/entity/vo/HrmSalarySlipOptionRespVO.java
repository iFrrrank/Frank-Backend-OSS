package com.frank.cloud.module.hrm.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.util.List;

@Schema(description = "管理后台 - HRM 工资条项 Response VO")
@Data
@Accessors(chain = true)
public class HrmSalarySlipOptionRespVO {

    @Schema(description = "薪资工资条选项名称")
    private String name;

    @Schema(description = "薪资工资条选项类型")
    private Integer type;

    @Schema(description = "编码")
    private Integer code;

    @Schema(description = "值")
    private BigDecimal value;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "排序")
    private Integer sort;

    @Schema(description = "子工资条项")
    private List<HrmSalarySlipOptionRespVO> children;
}
