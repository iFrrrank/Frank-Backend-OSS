package com.frank.cloud.module.pay.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import com.frank.cloud.module.enums.PayChannelEnum;
import com.frank.cloud.module.enums.PayTransferStatusEnum;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * 转账单
 */
@Data
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
@TableName(value = "pay_transfer", autoResultMap = true)
public class PayTransferDO extends BaseDO {

    /**
     * 转账单 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 转账单号
     */
    @TableField("no")
    private String no;

    /**
     * 应用 Id
     * 关联 {@link PayAppDO#getId()}
     */
    @TableField("app_id")
    private Long appId;

    /**
     * 转账渠道 Id
     * 关联 {@link PayChannelDO#getId()}
     */
    @TableField("channel_id")
    private Long channelId;

    /**
     * 转账渠道编码
     * 枚举 {@link PayChannelEnum}
     */
    @TableField("channel_code")
    private String channelCode;

    /**
     * 用户 Id
     */
    @TableField("user_id")
    private Long userId;

    /**
     * 用户类型
     */
    @TableField("user_type")
    private Integer userType;

    /**
     * 商户转账单编号
     * 例如说，内部系统 A 的订单号，需要保证每个 PayAppDO 唯一
     */
    @TableField("merchant_transfer_id")
    private String merchantTransferId;

    /**
     * 转账标题
     */
    @TableField("subject")
    private String subject;

    /**
     * 转账金额，单位：分
     */
    @TableField("price")
    private Integer price;

    /**
     * 收款人账号
     */
    @TableField("user_account")
    private String userAccount;

    /**
     * 收款人姓名
     */
    @TableField("user_name")
    private String userName;

    /**
     * 转账状态
     * 枚举 {@link PayTransferStatusEnum}
     */
    @TableField("status")
    private Integer status;

    /**
     * 订单转账成功时间
     */
    @TableField("success_time")
    private LocalDateTime successTime;

    /**
     * 异步通知地址
     */
    @TableField("notify_url")
    private String notifyUrl;

    /**
     * 用户 IP
     */
    @TableField("user_ip")
    private String userIp;

    /**
     * 渠道的额外参数
     */
    @TableField(value = "channel_extras", typeHandler = JacksonTypeHandler.class)
    private Map<String, String> channelExtras;

    /**
     * 渠道转账单号
     */
    @TableField("channel_transfer_no")
    private String channelTransferNo;

    /**
     * 调用渠道的错误码
     */
    @TableField("channel_error_code")
    private String channelErrorCode;

    /**
     * 调用渠道的错误提示
     */
    @TableField("channel_error_msg")
    private String channelErrorMsg;

    /**
     * 渠道的同步/异步通知的内容
     */
    @TableField("channel_notify_data")
    private String channelNotifyData;

    /**
     * 渠道 package 信息
     * 特殊：目前只有微信转账有这个东西！
     *
     * @see <a href="https://pay.weixin.qq.com/doc/v3/merchant/4012716430">JSAPI 调起用户确认收款</a>
     */
    @TableField("channel_package_info")
    private String channelPackageInfo;
}
