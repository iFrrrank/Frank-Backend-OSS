package com.frank.cloud.module.trade.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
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
     */
    @TableField("type")
    private Byte type;

    /**
     * 真实姓名
     */
    @TableField("name")
    private String name;

    /**
     * 账号
     */
    @TableField("account_no")
    private String accountNo;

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
    @TableField("account_qr_code_url")
    private String accountQrCodeUrl;

    /**
     * 状态，0：审核中，10：审核通过 20：审核不通过；预留：11-提现成功；21-提现失败
     */
    @TableField("status")
    private Byte status;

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
}
