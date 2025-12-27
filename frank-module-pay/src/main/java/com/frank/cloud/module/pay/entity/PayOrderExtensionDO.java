package com.frank.cloud.module.pay.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import com.frank.cloud.module.enums.PayOrderStatusEnum;
import com.frank.cloud.module.pay.framework.pay.core.client.dto.order.PayOrderRespDTO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.util.Map;

/**
 * 支付订单拓展 DO
 * 每次调用支付渠道，都会生成一条对应记录
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
@TableName(value = "pay_order_extension", autoResultMap = true)
public class PayOrderExtensionDO extends BaseDO {

    /**
     * 订单拓展 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 外部订单号，根据规则生成
     * 调用支付渠道时，使用该字段作为对接的订单号：
     * 1. 微信支付：对应 <a href="https://pay.weixin.qq.com/wiki/doc/apiv3/apis/chapter3_1_1.shtml">JSAPI 支付</a> 的 out_trade_no 字段
     * 2. 支付宝支付：对应 <a href="https://opendocs.alipay.com/open/270/105898">电脑网站支付</a> 的 out_trade_no 字段
     * 例如说，P202110132239124200055
     */
    @TableField("no")
    private String no;

    /**
     * 订单号
     * 关联 {@link PayOrderDO#getId()}
     */
    @TableField("order_id")
    private Long orderId;

    /**
     * 支付渠道 Id
     * 关联 {@link PayChannelDO#getId()}
     */
    @TableField("channel_id")
    private Long channelId;

    /**
     * 支付渠道编码
     */
    @TableField("channel_code")
    private String channelCode;

    /**
     * 用户 IP
     */
    @TableField("user_ip")
    private String userIp;

    /**
     * 支付状态
     * 枚举 {@link PayOrderStatusEnum}
     */
    @TableField("status")
    private Integer status;

    /**
     * 支付渠道的额外参数
     * 参见 <a href="https://www.pingxx.com/api/">支付渠道参数说明</a>
     */
    @TableField(value = "channel_extras", typeHandler = JacksonTypeHandler.class)
    private Map<String, String> channelExtras;

    /**
     * 调用渠道的错误码
     */
    @TableField("channel_error_code")
    private String channelErrorCode;

    /**
     * 调用渠道报错时，错误信息
     */
    @TableField("channel_error_msg")
    private String channelErrorMsg;

    /**
     * 支付渠道的同步/异步通知的内容
     * 对应 {@link PayOrderRespDTO#getRawData()}
     */
    @TableField("channel_notify_data")
    private String channelNotifyData;
}
