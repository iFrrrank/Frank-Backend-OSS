package com.frank.cloud.module.api.dto;

import com.frank.cloud.module.enums.PayChannelEnum;
import com.frank.cloud.module.enums.PayTransferStatusEnum;
import lombok.Data;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

@Data
@Accessors(chain = true)
public class PayTransferRespDTO {

    /**
     * Id
     */
    private Long id;

    /**
     * 转账单号
     */
    private String no;

    /**
     * 转账渠道编码
     * 枚举 {@link PayChannelEnum}
     */
    private String channelCode;

    /**
     * 商户转账单 Id
     */
    private String merchantTransferId;

    /**
     * 转账金额，单位：分
     */
    private Integer price;

    /**
     * 转账状态
     * 枚举 {@link PayTransferStatusEnum}
     */
    private Integer status;

    /**
     * 订单转账成功时间
     */
    private LocalDateTime successTime;

    /**
     * 调用渠道的错误码
     */
    private String channelErrorCode;

    /**
     * 调用渠道的错误提示
     */
    private String channelErrorMsg;

    /**
     * 渠道 package 信息
     * 特殊：目前只有微信转账有这个！
     *
     * @see <a href="https://pay.weixin.qq.com/doc/v3/merchant/4012716430">JSAPI 调起用户确认收款</a>
     */
    private String channelPackageInfo;

    /**
     * 渠道商户号
     * 特殊：目前只有微信转账有这个东西！
     *
     * @see <a href="https://pay.weixin.qq.com/doc/v3/merchant/4012716430">JSAPI 调起用户确认收款</a>
     */
    private String channelMchId;
}
