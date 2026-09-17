package com.frank.cloud.module.pay.service.impl;

import cn.hutool.core.util.StrUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.pay.entity.PayWalletRechargePackageDO;
import com.frank.cloud.module.pay.entity.convert.PayWalletRechargePackageConvert;
import com.frank.cloud.module.pay.entity.vo.WalletRechargePackageCreateReqVO;
import com.frank.cloud.module.pay.entity.vo.WalletRechargePackagePageReqVO;
import com.frank.cloud.module.pay.entity.vo.WalletRechargePackageUpdateReqVO;
import com.frank.cloud.module.pay.mapper.PayWalletRechargePackageMapper;
import com.frank.cloud.module.pay.service.PayWalletRechargePackageService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.WALLET_RECHARGE_PACKAGE_NAME_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.WALLET_RECHARGE_PACKAGE_NOT_FOUND;

/**
 * 钱包充值套餐 Service 实现类
 */
@Service
public class PayWalletRechargePackageServiceImpl implements PayWalletRechargePackageService {

    @Resource
    private PayWalletRechargePackageMapper walletRechargePackageMapper;

    /**
     * 创建钱包充值套餐
     *
     * @param createReqVO 创建钱包充值套餐请求
     * @return 充值套餐 Id
     */
    @Override
    public Long createWalletRechargePackage(WalletRechargePackageCreateReqVO createReqVO) {
        // 校验套餐名称是否唯一
        validateRechargePackageNameUnique(null, createReqVO.getName());

        // 插入
        PayWalletRechargePackageDO walletRechargePackage = PayWalletRechargePackageConvert.INSTANCE.convert(createReqVO);
        walletRechargePackageMapper.insert(walletRechargePackage);
        // 返回
        return walletRechargePackage.getId();
    }

    /**
     * 更新钱包充值套餐
     *
     * @param updateReqVO 更新钱包充值套餐请求
     */
    @Override
    public void updateWalletRechargePackage(WalletRechargePackageUpdateReqVO updateReqVO) {
        // 校验充值套餐是否存在
        validateWalletRechargePackageExists(updateReqVO.getId());
        // 校验套餐名是否唯一
        validateRechargePackageNameUnique(updateReqVO.getId(), updateReqVO.getName());
        // 更新
        PayWalletRechargePackageDO updateObj = PayWalletRechargePackageConvert.INSTANCE.convert(updateReqVO);
        walletRechargePackageMapper.updateById(updateObj);
    }

    /**
     * 删除钱包充值套餐
     *
     * @param id 充值套餐 Id
     */
    @Override
    public void deleteWalletRechargePackage(Long id) {
        // 校验充值套餐是否存在
        validateWalletRechargePackageExists(id);
        // 删除
        walletRechargePackageMapper.deleteById(id);
    }

    /**
     * 获取钱包充值套餐
     *
     * @param packageId 充值套餐 Id
     */
    @Override
    public PayWalletRechargePackageDO getWalletRechargePackage(Long packageId) {
        return walletRechargePackageMapper.selectById(packageId);
    }

    /**
     * 获取钱包充值套餐分页列表
     *
     * @param pageVO 钱包充值套餐分页请求
     * @return 钱包充值套餐分页列表
     */
    @Override
    public PageResult<PayWalletRechargePackageDO> getWalletRechargePackagePage(WalletRechargePackagePageReqVO pageVO) {
        return walletRechargePackageMapper.selectPage(pageVO);
    }

    /**
     * 校验套餐名称是否唯一
     *
     * @param id   套餐 Id
     * @param name 套餐名称
     */
    private void validateRechargePackageNameUnique(Long id, String name) {
        if (StrUtil.isBlank(name)) {
            return;
        }
        PayWalletRechargePackageDO rechargePackage = walletRechargePackageMapper.selectByName(name);
        if (rechargePackage == null) {
            return;
        }
        if (id == null) {
            throw exception(WALLET_RECHARGE_PACKAGE_NAME_EXISTS);
        }
        if (!id.equals(rechargePackage.getId())) {
            throw exception(WALLET_RECHARGE_PACKAGE_NAME_EXISTS);
        }
    }

    /**
     * 校验充值套餐是否存在
     *
     * @param id 充值套餐 Id
     */
    private void validateWalletRechargePackageExists(Long id) {
        if (walletRechargePackageMapper.selectById(id) == null) {
            throw exception(WALLET_RECHARGE_PACKAGE_NOT_FOUND);
        }
    }
}
