package com.frank.cloud.module.product.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 商品收藏 Response VO")
@Data
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class ProductFavoriteRespVO extends ProductSpuRespVO {

    @Schema(description = "用户 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long userId;

    @Schema(description = "spu Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "2048")
    private Long spuId;
}
