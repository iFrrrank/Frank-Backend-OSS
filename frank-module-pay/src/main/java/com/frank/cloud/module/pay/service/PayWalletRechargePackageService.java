package com.frank.cloud.module.pay.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.pay.entity.PayWalletRechargePackageDO;
import com.frank.cloud.module.pay.entity.vo.WalletRechargePackageCreateReqVO;
import com.frank.cloud.module.pay.entity.vo.WalletRechargePackagePageReqVO;
import com.frank.cloud.module.pay.entity.vo.WalletRechargePackageUpdateReqVO;

import javax.validation.Valid;

/**
 * 钱包充值套餐 Service 接口
 */
public interface PayWalletRechargePackageService {

    /**
     * 创建钱包充值套餐
     *
     * @param createReqVO 创建钱包充值套餐请求
     * @return 充值套餐 Id
     */
    Long createWalletRechargePackage(@Valid WalletRechargePackageCreateReqVO createReqVO);

    /**
     * 更新钱包充值套餐
     *
     * @param updateReqVO 更新钱包充值套餐请求
     */
    void updateWalletRechargePackage(@Valid WalletRechargePackageUpdateReqVO updateReqVO);

    /**
     * 删除钱包充值套餐
     *
     * @param id 充值套餐 Id
     */
    void deleteWalletRechargePackage(Long id);

    /**
     * 获取钱包充值套餐
     *
     * @param packageId 充值套餐 Id
     */
    PayWalletRechargePackageDO getWalletRechargePackage(Long packageId);

    /**
     * 获取钱包充值套餐分页列表
     *
     * @param pageVO 钱包充值套餐分页请求
     * @return 钱包充值套餐分页列表
     */
    PageResult<PayWalletRechargePackageDO> getWalletRechargePackagePage(@Valid WalletRechargePackagePageReqVO pageVO);
}
