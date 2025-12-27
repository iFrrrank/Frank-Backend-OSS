package com.frank.cloud.module.pay.service;

import com.frank.cloud.module.pay.entity.PayWalletDO;

public interface PayWalletService {

    /**
     * 获取钱包详情
     * 如果不存在，则创建钱包。由于用户注册时候不会创建钱包
     *
     * @param userId   用户 Id
     * @param userType 用户类型
     */
    PayWalletDO getOrCreateWallet(Long userId, Integer userType);
}
