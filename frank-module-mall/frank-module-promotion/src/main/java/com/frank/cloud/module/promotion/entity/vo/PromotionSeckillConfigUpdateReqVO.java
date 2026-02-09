package com.frank.cloud.module.promotion.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - 秒杀配置更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PromotionSeckillConfigUpdateReqVO extends PromotionSeckillConfigBaseVO {

    @Schema(description = "秒杀配置 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "秒杀配置 Id 不能为空")
    private Long id;
}
