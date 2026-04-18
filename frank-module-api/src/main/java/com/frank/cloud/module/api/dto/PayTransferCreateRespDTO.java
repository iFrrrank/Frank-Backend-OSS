package com.frank.cloud.module.api.dto;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 转账单创建 Response DTO
 */
@Data
@Accessors(chain = true)
public class PayTransferCreateRespDTO {

    /**
     * Id
     */
    private Long id;

    /**
     * 渠道 package 信息
     * 特殊：目前只有微信转账有这个东西！
     *
     * @see <a href="https://pay.weixin.qq.com/doc/v3/merchant/4012716430">JSAPI 调起用户确认收款</a>
     */
    private String channelPackageInfo;
}
