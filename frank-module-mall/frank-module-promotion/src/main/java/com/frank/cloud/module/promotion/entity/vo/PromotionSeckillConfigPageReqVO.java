package com.frank.cloud.module.promotion.entity.vo;

import com.frank.cloud.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 秒杀配置分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PromotionSeckillConfigPageReqVO extends PageParam {

    @Schema(description = "秒杀配置名称", example = "上午场")
    private String name;

    @Schema(description = "状态", example = "0")
    private Integer status;
}
