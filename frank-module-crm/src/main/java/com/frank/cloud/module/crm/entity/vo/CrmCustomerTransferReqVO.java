package com.frank.cloud.module.crm.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.List;

@Schema(description = "管理后台 - CRM 客户转移 Request VO")
@Data
public class CrmCustomerTransferReqVO {

    @Schema(description = "客户 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "客户 Id 不能为空")
    private Long id;

    @Schema(description = "新负责人的用户 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "2048")
    @NotNull(message = "新负责人的用户 Id 不能为空")
    private Long newOwnerUserId;

    @Schema(description = "老负责人加入团队后的权限级别，如果 null 说明移除", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    private Integer oldOwnerPermissionLevel;

    /**
     * 转移客户时，需要额外有【联系人】【商机】【合同】的 checkbox 选择。选中时，也一起转移
     */
    @Schema(description = "同时转移", requiredMode = Schema.RequiredMode.REQUIRED, example = "4096")
    private List<Integer> toBizTypes;
}
