package com.frank.cloud.module.promotion.entity.vo;

import com.frank.cloud.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 满减送活动分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PromotionRewardActivityPageReqVO extends PageParam {

    @Schema(description = "满减送活动标题", example = "满啦满啦")
    private String name;

    @Schema(description = "活动状态", example = "1")
    private Integer status;
}
