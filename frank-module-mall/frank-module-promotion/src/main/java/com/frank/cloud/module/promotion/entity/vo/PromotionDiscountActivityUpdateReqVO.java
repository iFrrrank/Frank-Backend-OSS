package com.frank.cloud.module.promotion.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.List;

@Schema(description = "管理后台 - 限时折扣活动更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PromotionDiscountActivityUpdateReqVO extends PromotionDiscountActivityBaseVO {

    @Schema(description = "限时折扣活动 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "限时折扣活动 Id 不能为空")
    private Long id;

    @NotEmpty(message = "商品列表不能为空")
    @Valid
    private List<Product> products;
}
