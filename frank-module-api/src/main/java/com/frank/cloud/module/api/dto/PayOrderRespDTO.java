package com.frank.cloud.module.api.dto;

import com.frank.cloud.module.enums.PayChannelEnum;
import com.frank.cloud.module.enums.PayOrderStatusEnum;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 支付单信息 Response DTO
 */
@Data
public class PayOrderRespDTO {

    /**
     * 订单号
     */
    private Long id;

    /**
     * 支付渠道编码
     * 参见 {@link PayChannelEnum} 枚举类
     */
    private String channelCode;

    /**
     * 商户订单编号
     * 例如说，内部系统 A 的订单号。需要保证每个 PayMerchantDO 唯一
     */
    private String merchantOrderId;

    /**
     * 商品标题
     */
    private String subject;

    /**
     * 支付金额，单位：分
     */
    private Integer price;

    /**
     * 支付状态
     * 参见 {@link PayOrderStatusEnum} 枚举
     */
    private Integer status;

    /**
     * 订单支付成功时间
     */
    private LocalDateTime successTime;

    /**
     * 渠道用户 Id
     * 例如说，微信 openid、支付宝账号
     */
    private String channelUserId;

    /**
     * 渠道订单号
     */
    private String channelOrderNo;
}
