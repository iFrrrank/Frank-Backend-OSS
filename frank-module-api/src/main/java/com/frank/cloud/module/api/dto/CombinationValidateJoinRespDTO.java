package com.frank.cloud.module.api.dto;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 校验参与拼团 Response DTO
 */
@Data
@Accessors(chain = true)
public class CombinationValidateJoinRespDTO {

    /**
     * 砍价活动 Id
     */
    private Long activityId;

    /**
     * 砍价活动名称
     */
    private String name;

    /**
     * 拼团金额
     */
    private Integer combinationPrice;
}
