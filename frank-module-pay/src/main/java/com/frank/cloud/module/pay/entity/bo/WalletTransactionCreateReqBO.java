package com.frank.cloud.module.pay.entity.bo;

import com.frank.cloud.framework.common.validation.InEnum;
import com.frank.cloud.module.enums.PayWalletBizTypeEnum;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

/**
 * 创建钱包流水 BO
 */
@Data
@Accessors(chain = true)
public class WalletTransactionCreateReqBO {

    /**
     * 钱包 Id
     *
     */
    @NotNull(message = "钱包 Id 不能为空")
    private Long walletId;

    /**
     * 交易金额，单位分
     * 正值表示余额增加，负值表示余额减少
     */
    @NotNull(message = "交易金额不能为空")
    private Integer price;

    /**
     * 交易后余额，单位分
     */
    @NotNull(message = "交易后余额不能为空")
    private Integer balance;

    /**
     * 关联业务分类
     * 枚举 {@link PayWalletBizTypeEnum#getType()}
     */
    @NotNull(message = "关联业务分类不能为空")
    @InEnum(PayWalletBizTypeEnum.class)
    private Integer bizType;

    /**
     * 关联业务 Id
     */
    @NotEmpty(message = "关联业务 Id 不能为空")
    private String bizId;

    /**
     * 流水说明
     */
    @NotEmpty(message = "流水说明不能为空")
    private String title;
}
