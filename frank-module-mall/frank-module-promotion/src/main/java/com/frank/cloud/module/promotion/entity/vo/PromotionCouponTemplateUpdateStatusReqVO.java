package com.frank.cloud.module.promotion.entity.vo;

import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.validation.InEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - 优惠劵模板更新状态 Request VO")
@Data
public class PromotionCouponTemplateUpdateStatusReqVO {

    @Schema(description = "优惠劵模板 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "优惠劵模板 Id 不能为空")
    private Long id;

    @Schema(description = "优惠劵模板状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "优惠劵模板状态不能为空")
    @InEnum(value = CommonStatusEnum.class, message = "修改状态必须是 {value}")
    private Integer status;
}
