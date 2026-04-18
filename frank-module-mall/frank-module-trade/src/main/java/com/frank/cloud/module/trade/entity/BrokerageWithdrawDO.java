package com.frank.cloud.module.trade.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import com.frank.cloud.module.enums.BrokerageWithdrawTypeEnum;
import com.frank.cloud.module.enums.PayChannelEnum;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

@Data
@ToString
@Accessors(chain = true)
@TableName("trade_brokerage_withdraw")
@EqualsAndHashCode(callSuper = true)
public class BrokerageWithdrawDO extends BaseDO {

    /**
     * Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户 Id
     */
    @TableField("user_id")
    private Long userId;

    /**
     * 提现金额
     */
    @TableField("price")
    private Integer price;

    /**
     * 提现手续费
     */
    @TableField("fee_price")
    private Integer feePrice;

    /**
     * 当前总佣金
     */
    @TableField("total_price")
    private Integer totalPrice;

    /**
     * 提现类型，1：钱包；2：银行卡；3：微信；4：支付宝
     * 枚举 {@link BrokerageWithdrawTypeEnum}
     */
    @TableField("type")
    private Integer type;

    /**
     * 真实姓名（提现姓名）
     * 1. {@link BrokerageWithdrawTypeEnum#BANK}：银行开户人
     * 2. {@link BrokerageWithdrawTypeEnum#WECHAT_API}：微信真名
     * 3. {@link BrokerageWithdrawTypeEnum#ALIPAY_API}：支付宝真名
     */
    @TableField("user_name")
    private String userName;

    /**
     * 提现账号
     * 1. {@link BrokerageWithdrawTypeEnum#BANK}：银行账号
     * 2. {@link BrokerageWithdrawTypeEnum#WECHAT_API}：微信 openid
     * 3. {@link BrokerageWithdrawTypeEnum#ALIPAY_API}：支付宝账号
     */
    @TableField("user_account")
    private String userAccount;

    /**
     * 银行名称
     */
    @TableField("bank_name")
    private String bankName;

    /**
     * 开户地址
     */
    @TableField("bank_address")
    private String bankAddress;

    /**
     * 收款码
     */
    @TableField("qr_code_url")
    private String qrCodeUrl;

    /**
     * 状态，0：审核中，10：审核通过 20：审核不通过；预留：11-提现成功；21-提现失败
     */
    @TableField("status")
    private Integer status;

    /**
     * 审核驳回原因
     */
    @TableField("audit_reason")
    private String auditReason;

    /**
     * 审核时间
     */
    @TableField("audit_time")
    private LocalDateTime auditTime;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 转账单编号
     */
    @TableField("pay_transfer_id")
    private Long payTransferId;

    /**
     * 转账渠道
     * 枚举 {@link PayChannelEnum}
     */
    @TableField("transfer_channel_code")
    private String transferChannelCode;

    /**
     * 转账成功时间
     */
    @TableField("transfer_time")
    private LocalDateTime transferTime;

    /**
     * 转账错误提示
     */
    @TableField("transfer_error_msg")
    private String transferErrorMsg;
}
