package com.frank.cloud.module.hrm.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Schema(description = "管理后台 - HRM 招聘状态数量 Response VO")
@Data
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class HrmRecruitStatusCountRespVO {

    @Schema(description = "状态", example = "1")
    private Integer status;

    @Schema(description = "数量", example = "12")
    private Long count;
}
