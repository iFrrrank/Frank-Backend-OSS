package com.frank.cloud.module.promotion.entity.vo;

import com.frank.cloud.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 砍价助力分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PromotionBargainHelpPageReqVO extends PageParam {

    @Schema(description = "砍价记录 Id", example = "1024")
    private Long recordId;
}
