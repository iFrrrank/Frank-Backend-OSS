package com.frank.cloud.module.promotion.entity.vo;

import com.frank.cloud.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 拼团活动分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PromotionCombinationActivityPageReqVO extends PageParam {

    @Schema(description = "拼团活动名称", example = "618大促")
    private String name;

    @Schema(description = "活动状态", example = "0")
    private Integer status;
}
