package com.frank.cloud.module.pay.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.enums.PayWalletBizTypeEnum;
import com.frank.cloud.module.pay.entity.PayWalletDO;
import com.frank.cloud.module.pay.entity.PayWalletTransactionDO;
import com.frank.cloud.module.pay.entity.vo.PayWalletPageReqVO;

import javax.validation.Valid;

public interface PayWalletService {

    /**
     * 获取钱包详情
     * 如果不存在，则创建钱包。由于用户注册时候不会创建钱包
     *
     * @param userId   用户 Id
     * @param userType 用户类型
     */
    PayWalletDO getOrCreateWallet(Long userId, Integer userType);

    /**
     * 获取钱包详情
     *
     * @param walletId 钱包 Id
     */
    PayWalletDO getWallet(Long walletId);

    /**
     * 钱包订单支付
     *
     * @param walletId   钱包 Id
     * @param outTradeNo 外部订单号
     * @param price      金额
     */
    PayWalletTransactionDO orderPay(Long walletId, String outTradeNo, Integer price);

    /**
     * 扣减钱包余额
     *
     * @param walletId 钱包 Id
     * @param bizId    业务关联 Id
     * @param bizType  业务关联分类
     * @param price    扣减金额
     * @return 钱包流水
     */
    PayWalletTransactionDO reduceWalletBalance(Long walletId, Long bizId, PayWalletBizTypeEnum bizType, Integer price);

    /**
     * 钱包订单支付退款
     *
     * @param outRefundNo 外部退款号
     * @param refundPrice 退款金额
     * @param reason      退款原因
     */
    PayWalletTransactionDO orderRefund(String outRefundNo, Integer refundPrice, String reason);

    /**
     * 增加钱包余额
     *
     * @param walletId 钱包 Id
     * @param bizId    业务关联 Id
     * @param bizType  业务关联分类
     * @param price    增加金额
     * @return 钱包流水
     */
    PayWalletTransactionDO addWalletBalance(Long walletId, String bizId, PayWalletBizTypeEnum bizType, Integer price);

    /**
     * 获取会员钱包分页列表
     *
     * @param pageVO 会员钱包分页请求
     * @return 会员钱包分页列表
     */
    PageResult<PayWalletDO> getWalletPage(@Valid PayWalletPageReqVO pageVO);

    /**
     * 冻结钱包部分余额
     *
     * @param id          钱包 Id
     * @param freezePrice 冻结金额
     */
    void freezePrice(Long id, Integer freezePrice);

    /**
     * 解冻钱包部分余额
     *
     * @param id            钱包 Id
     * @param unfreezePrice 解冻金额
     */
    void unfreezePrice(Long id, Integer unfreezePrice);
}
