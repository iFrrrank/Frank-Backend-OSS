package com.frank.cloud.module.fms.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - FMS 财务指标 Response VO")
@Data
@Accessors(chain = true)
public class FmsFinanceIndicatorRespVO {

    @Schema(description = "指标编号", example = "1024")
    private Long id;

    @Schema(description = "账套 Id", example = "1")
    private Long accountSetId;

    @Schema(description = "指标名称", example = "现金")
    private String name;

    @Schema(description = "指标编码", example = "cash")
    private String code;

    @Schema(description = "取数报表类型", example = "1")
    private Integer type;

    @Schema(description = "指标公式")
    private String formula;

    @Schema(description = "展示顺序", example = "10")
    private Integer sort;

    @Schema(description = "状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "0")
    private Integer status;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;
}
