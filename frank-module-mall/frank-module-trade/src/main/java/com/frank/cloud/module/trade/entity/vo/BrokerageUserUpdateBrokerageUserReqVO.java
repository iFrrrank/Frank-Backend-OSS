package com.frank.cloud.module.trade.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - 分销用户 - 修改推广员 Request VO")
@Data
@ToString(callSuper = true)
public class BrokerageUserUpdateBrokerageUserReqVO {

    @Schema(description = "用户 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "用户 Id 不能为空")
    private Long id;

    @Schema(description = "推广员 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "2048")
    @NotNull(message = "推广员 Id 不能为空")
    private Long bindUserId;
}
