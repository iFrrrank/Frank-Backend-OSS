package com.frank.cloud.module.pay.entity;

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
    @TableId
    @TableField("id")
    private Long id;

    /**
     * 用户 Id
     * 关联 MemberUserDO 的 id 编号
     * 关联 AdminUserDO 的 id 编号
     */
    private Long userId;

    /**
     * 用户类型, 预留 多商户转帐可能需要用到
     * 关联 {@link UserTypeEnum}
     */
    private Integer userType;

    /**
     * 余额，单位分
     */
    private Integer balance;

    /**
     * 冻结金额，单位分
     */
    private Integer freezePrice;

    /**
     * 累计支出，单位分
     */
    private Integer totalExpense;

    /**
     * 累计充值，单位分
     */
    private Integer totalRecharge;
}
