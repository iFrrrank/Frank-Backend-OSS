package com.frank.cloud.module.promotion.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

@Schema(description = "管理后台 - 秒杀活动创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PromotionSeckillActivityCreateReqVO extends PromotionSeckillActivityBaseVO {

    @Schema(description = "秒杀商品列表", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<PromotionSeckillProductBaseVO> products;
}
