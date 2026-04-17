package com.frank.cloud.module.pay.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.common.enums.UserTypeEnum;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 会员钱包
 */
@Data
@Accessors(chain = true)
@TableName(value = "pay_wallet")
@EqualsAndHashCode(callSuper = true)
public class PayWalletDO extends BaseDO {

    /**
     * Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户 Id
     * 关联 MemberUserDO 的 id 编号
     * 关联 AdminUserDO 的 id 编号
     */
    @TableField("user_id")
    private Long userId;

    /**
     * 用户类型
     * 预留，多商户转帐可能需要用到
     * 关联 {@link UserTypeEnum}
     */
    @TableField("user_type")
    private Integer userType;

    /**
     * 余额，单位分
     */
    @TableField("balance")
    private Integer balance;

    /**
     * 冻结金额，单位分
     */
    @TableField("freeze_price")
    private Integer freezePrice;

    /**
     * 累计支出，单位分
     */
    @TableField("total_expense")
    private Integer totalExpense;

    /**
     * 累计充值，单位分
     */
    @TableField("total_recharge")
    private Integer totalRecharge;
}
