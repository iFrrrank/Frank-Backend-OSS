package com.frank.cloud.module.api.dto;

import lombok.Data;

/**
 * 校验参与砍价 Response DTO
 */
@Data
public class BargainValidateJoinRespDTO {

    /**
     * 砍价活动 Id
     */
    private Long activityId;

    /**
     * 砍价活动名称
     */
    private String name;

    /**
     * 砍价金额
     */
    private Integer bargainPrice;
}
