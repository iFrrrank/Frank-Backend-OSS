package com.frank.cloud.module.pay.service.impl;

import com.frank.cloud.module.pay.entity.PayWalletDO;
import com.frank.cloud.module.pay.mapper.PayWalletMapper;
import com.frank.cloud.module.pay.service.PayWalletService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;

@Service
@Slf4j
public class PayWalletServiceImpl implements PayWalletService {

    @Resource
    private PayWalletMapper walletMapper;

    /**
     * 获取钱包详情
     * 如果不存在，则创建钱包。由于用户注册时候不会创建钱包
     *
     * @param userId   用户 Id
     * @param userType 用户类型
     * @return 钱包详情
     */
    @Override
    public PayWalletDO getOrCreateWallet(Long userId, Integer userType) {
        PayWalletDO wallet = walletMapper.selectByUserIdAndType(userId, userType);
        if (wallet == null) {
            wallet = new PayWalletDO().setUserId(userId).setUserType(userType).setBalance(0).setTotalExpense(0).setTotalRecharge(0);
            wallet.setCreateTime(LocalDateTime.now());
            walletMapper.insert(wallet);
        }
        return wallet;
    }
}
