package com.frank.cloud.module.promotion.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * 拼团商品 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class PromotionCombinationProductBaseVO {

    @Schema(description = "商品 SPU Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "商品 SPU Id 不能为空")
    private Long spuId;

    @Schema(description = "商品 SKU Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "2048")
    @NotNull(message = "商品 SKU Id 不能为空")
    private Long skuId;

    @Schema(description = "拼团价格，单位：分", requiredMode = Schema.RequiredMode.REQUIRED, example = "38324")
    @NotNull(message = "拼团价格不能为空")
    private Integer combinationPrice;
}
