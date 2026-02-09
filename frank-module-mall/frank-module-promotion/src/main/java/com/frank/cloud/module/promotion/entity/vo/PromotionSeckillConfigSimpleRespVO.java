package com.frank.cloud.module.promotion.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - 秒杀配置精简信息 Response VO")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PromotionSeckillConfigSimpleRespVO {

    @Schema(description = "秒杀配置 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "秒杀配置 Id 不能为空")
    private Long id;

    @Schema(description = "秒杀配置名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "早上场")
    @NotNull(message = "秒杀配置名称不能为空")
    private String name;

    @Schema(description = "开始时间点", requiredMode = Schema.RequiredMode.REQUIRED, example = "09:00:00")
    private String startTime;

    @Schema(description = "结束时间点", requiredMode = Schema.RequiredMode.REQUIRED, example = "16:00:00")
    private String endTime;
}
