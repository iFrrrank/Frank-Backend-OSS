package com.frank.cloud.module.pay.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import com.frank.cloud.module.enums.PayWalletBizTypeEnum;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 会员钱包流水
 */

@Data
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
@TableName(value = "pay_wallet_transaction")
public class PayWalletTransactionDO extends BaseDO {

    /**
     * Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 流水号
     */
    @TableField("no")
    private String no;

    /**
     * 钱包 Id
     * 关联 {@link PayWalletDO#getId()}
     */
    @TableField("wallet_id")
    private Long walletId;

    /**
     * 关联业务分类
     * 枚举 {@link PayWalletBizTypeEnum#getType()}
     */
    @TableField("biz_type")
    private Integer bizType;

    /**
     * 关联业务 Id
     */
    @TableField("biz_id")
    private String bizId;

    /**
     * 流水说明
     */
    @TableField("title")
    private String title;

    /**
     * 交易金额，单位分
     * 正值表示余额增加，负值表示余额减少
     */
    @TableField("price")
    private Integer price;

    /**
     * 交易后余额，单位分
     */
    @TableField("balance")
    private Integer balance;
}
