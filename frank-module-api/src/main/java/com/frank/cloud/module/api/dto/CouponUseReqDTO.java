package com.frank.cloud.module.api.dto;

import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotNull;

/**
 * 优惠劵使用 Request DTO
 */
@Data
@Accessors(chain = true)
public class CouponUseReqDTO {

    /**
     * 优惠劵 Id
     */
    @NotNull(message = "优惠劵 Id 不能为空")
    private Long id;

    /**
     * 用户 Id
     */
    @NotNull(message = "用户 Id 不能为空")
    private Long userId;

    /**
     * 订单编号
     */
    @NotNull(message = "订单编号不能为空")
    private Long orderId;
}
