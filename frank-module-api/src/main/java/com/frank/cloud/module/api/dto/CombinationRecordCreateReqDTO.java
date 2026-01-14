package com.frank.cloud.module.api.dto;

import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * 拼团记录的创建 Request DTO
 */
@Data
public class CombinationRecordCreateReqDTO {

    /**
     * 拼团活动 Id
     */
    @NotNull(message = "拼团活动 Id 不能为空")
    private Long activityId;

    /**
     * 商品 SPU Id
     */
    @NotNull(message = "商品 SPU Id 不能为空")
    private Long spuId;

    /**
     * 商品 SKU Id
     */
    @NotNull(message = "商品 SKU Id 不能为空")
    private Long skuId;

    /**
     * 购买的商品数量
     */
    @NotNull(message = "购买数量不能为空")
    private Integer count;

    /**
     * 订单编号
     */
    @NotNull(message = "订单编号不能为空")
    private Long orderId;

    /**
     * 用户 Id
     */
    @NotNull(message = "用户 Id 不能为空")
    private Long userId;

    /**
     * 团长 Id
     */
    private Long headId;

    /**
     * 拼团商品单价
     */
    @NotNull(message = "拼团商品单价不能为空")
    private Integer combinationPrice;
}
