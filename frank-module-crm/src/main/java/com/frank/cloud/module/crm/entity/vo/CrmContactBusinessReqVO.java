package com.frank.cloud.module.crm.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * 【联系人关联商机】用于关联，取消关联的操作
 */
@Schema(description = "管理后台 - CRM 联系人商机 Request VO")
@Data
@Accessors(chain = true)
public class CrmContactBusinessReqVO {

    @Schema(description = "联系人 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "联系人不能为空")
    private Long contactId;

    @Schema(description = "商机 Id 数组", requiredMode = Schema.RequiredMode.REQUIRED, example = "2046")
    @NotEmpty(message = "商机不能为空")
    private List<Long> businessIds;
}
