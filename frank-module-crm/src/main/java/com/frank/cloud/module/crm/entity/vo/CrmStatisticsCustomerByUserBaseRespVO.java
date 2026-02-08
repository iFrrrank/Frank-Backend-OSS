package com.frank.cloud.module.crm.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 用户客户统计响应 Base Response VO
 * 目的：可以统一拼接子 VO 的 ownerUserId、ownerUserName 属性
 */
@Data
@Accessors(chain = true)
public class CrmStatisticsCustomerByUserBaseRespVO {

    @Schema(description = "负责人 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long ownerUserId;

    @Schema(description = "负责人", requiredMode = Schema.RequiredMode.REQUIRED, example = "Frank")
    private String ownerUserName;
}
