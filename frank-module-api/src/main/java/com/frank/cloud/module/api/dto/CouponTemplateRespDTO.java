package com.frank.cloud.module.api.dto;

import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import lombok.Data;

/**
 * 优惠券模版 Response DTO
 */
@Data
public class CouponTemplateRespDTO {

    /**
     * 优惠券模版 Id
     */
    private Long id;

    /**
     * 优惠劵名称
     */
    private String name;

    /**
     * 优惠劵状态
     * 枚举 {@link CommonStatusEnum}
     */
    private Integer status;
}
