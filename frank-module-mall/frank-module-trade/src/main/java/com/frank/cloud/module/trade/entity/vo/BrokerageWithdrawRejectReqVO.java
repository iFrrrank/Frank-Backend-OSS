package com.frank.cloud.module.trade.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - 驳回申请 Request VO")
@Data
@ToString(callSuper = true)
public class BrokerageWithdrawRejectReqVO {

    @Schema(description = "Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "Id 不能为空")
    private Long id;

    @Schema(description = "审核驳回原因", example = "拒绝")
    @NotEmpty(message = "审核驳回原因不能为空")
    private String auditReason;
}
