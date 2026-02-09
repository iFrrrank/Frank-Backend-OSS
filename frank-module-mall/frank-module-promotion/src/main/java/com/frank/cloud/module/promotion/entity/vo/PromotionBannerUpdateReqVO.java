package com.frank.cloud.module.promotion.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - Banner更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PromotionBannerUpdateReqVO extends PromotionBannerBaseVO {

    @Schema(description = "Banner Id", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "Banner Id 不能为空")
    private Long id;
}
