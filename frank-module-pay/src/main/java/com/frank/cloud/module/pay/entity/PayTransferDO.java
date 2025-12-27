package com.frank.cloud.module.pay.entity;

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
    @TableId
    private Long id;

    /**
     * 转账单号
     */
    private String no;

    /**
     * 应用 Id
     * 关联 {@link PayAppDO#getId()}
     */
    private Long appId;

    /**
     * 转账渠道 Id
     * 关联 {@link PayChannelDO#getId()}
     */
    private Long channelId;

    /**
     * 转账渠道编码
     * 枚举 {@link PayChannelEnum}
     */
    private String channelCode;

    /**
     * 用户 Id
     */
    private Long userId;

    /**
     * 用户类型
     */
    private Integer userType;

    /**
     * 商户转账单编号
     * 例如说，内部系统 A 的订单号，需要保证每个 PayAppDO 唯一
     */
    private String merchantTransferId;

    /**
     * 转账标题
     */
    private String subject;

    /**
     * 转账金额，单位：分
     */
    private Integer price;

    /**
     * 收款人账号
     */
    private String userAccount;

    /**
     * 收款人姓名
     */
    private String userName;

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
     * 异步通知地址
     */
    private String notifyUrl;

    /**
     * 用户 IP
     */
    private String userIp;

    /**
     * 渠道的额外参数
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private Map<String, String> channelExtras;

    /**
     * 渠道转账单号
     */
    private String channelTransferNo;

    /**
     * 调用渠道的错误码
     */
    private String channelErrorCode;

    /**
     * 调用渠道的错误提示
     */
    private String channelErrorMsg;

    /**
     * 渠道的同步/异步通知的内容
     */
    private String channelNotifyData;

    /**
     * 渠道 package 信息
     * 特殊：目前只有微信转账有这个东西！
     *
     * @see <a href="https://pay.weixin.qq.com/doc/v3/merchant/4012716430">JSAPI 调起用户确认收款</a>
     */
    private String channelPackageInfo;
}
