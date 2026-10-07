package com.frank.cloud.module.hrm.entity.vo;

import com.frank.cloud.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

@Schema(description = "管理后台 - HRM 招聘渠道分页 Request VO")
@Data
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
public class HrmRecruitChannelPageReqVO extends PageParam {

    @Schema(description = "渠道名称，模糊匹配", example = "BOSS")
    private String name;

    @Schema(description = "状态", example = "0")
    private Integer status;
}
