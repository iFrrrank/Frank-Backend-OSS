package com.frank.cloud.module.trade.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 商品属性值的明细 Response VO")
@Data
public class ProductPropertyValueDetailRespVO {

    @Schema(description = "属性 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long propertyId;

    @Schema(description = "属性名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "颜色")
    private String propertyName;

    @Schema(description = "属性值 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "2048")
    private Long valueId;

    @Schema(description = "属性值名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "红色")
    private String valueName;
}
