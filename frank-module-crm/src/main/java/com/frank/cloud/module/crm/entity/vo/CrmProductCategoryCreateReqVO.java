package com.frank.cloud.module.crm.entity.vo;

import com.mzt.logapi.starter.annotation.DiffLogField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - CRM 产品分类创建/更新 Request VO")
@Data
public class CrmProductCategoryCreateReqVO {

    @Schema(description = "产品分类 Id", example = "1024")
    private Long id;

    @Schema(description = "产品分类名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "Frank")
    @NotNull(message = "产品分类名称不能为空")
    @DiffLogField(name = "产品分类名称")
    private String name;

    @Schema(description = "父级 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "2048")
    @NotNull(message = "父级 Id 不能为空")
    private Long parentId;
}
