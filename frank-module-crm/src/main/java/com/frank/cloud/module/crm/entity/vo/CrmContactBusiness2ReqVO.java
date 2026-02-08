package com.frank.cloud.module.crm.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.List;

// 【商机关联联系人】用于关联，取消关联的操作
@Schema(description = "管理后台 - CRM 联系人商机 Request VO")
@Data
public class CrmContactBusiness2ReqVO {

    @Schema(description = "商机 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "商机不能为空")
    private Long businessId;

    @Schema(description = "联系人 Id 数组", requiredMode = Schema.RequiredMode.REQUIRED, example = "2048")
    @NotEmpty(message = "联系人 Id 数组不能为空")
    private List<Long> contactIds;
}
