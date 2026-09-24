package com.frank.cloud.module.hrm.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - HRM 标准参保类型列表 Request VO")
@Data
public class HrmInsuranceStandardTypeListReqVO {

    @Schema(description = "参保地区 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "440300")
    @NotNull(message = "参保城市不能为空")
    private Integer areaId;
}
