package com.frank.cloud.module.product.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - 商品属性值新增/更新 Request VO")
@Data
public class ProductPropertyValueSaveReqVO {

    @Schema(description = "属性值 Id", example = "1024")
    private Long id;

    @Schema(description = "属性 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "属性 Id 不能为空")
    private Long propertyId;

    @Schema(description = "属性值名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "红色")
    @NotEmpty(message = "属性值名称不能为空")
    private String name;

    @Schema(description = "备注", example = "这是一个备注")
    private String remark;
}
