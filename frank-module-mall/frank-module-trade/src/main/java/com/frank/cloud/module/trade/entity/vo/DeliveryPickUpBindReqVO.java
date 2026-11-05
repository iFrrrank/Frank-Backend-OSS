package com.frank.cloud.module.trade.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.List;

@Schema(description = "管理后台 - 自提门店绑定核销人 Request VO")
@Data
@ToString(callSuper = true)
public class DeliveryPickUpBindReqVO {

    @Schema(description = "自提门店 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "自提门店 Id 不能为空")
    private Long id;

    @Schema(description = "绑定用户 Ids", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024,2048")
    @NotEmpty(message = "绑定用户 Ids 不能未空")
    private List<Long> verifyUserIds;
}
