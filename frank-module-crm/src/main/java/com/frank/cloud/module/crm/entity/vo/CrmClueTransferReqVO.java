package com.frank.cloud.module.crm.entity.vo;

import com.frank.cloud.framework.common.validation.InEnum;
import com.frank.cloud.module.enums.CrmPermissionLevelEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - 线索转移 Request VO")
@Data
public class CrmClueTransferReqVO {

    @Schema(description = "线索 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "线索 Id 不能为空")
    private Long id;

    @Schema(description = "新负责人的用户 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "2046")
    @NotNull(message = "新负责人的用户 Id 不能为空")
    private Long newOwnerUserId;

    @Schema(description = "老负责人加入团队后的权限级别，如果 null 说明移除", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @InEnum(value = CrmPermissionLevelEnum.class)
    private Integer oldOwnerPermissionLevel;
}
