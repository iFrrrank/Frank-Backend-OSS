package com.frank.cloud.module.pay.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.enums.PayWalletBizTypeEnum;
import com.frank.cloud.module.pay.entity.PayWalletDO;
import com.frank.cloud.module.pay.entity.PayWalletTransactionDO;
import com.frank.cloud.module.pay.entity.bo.WalletTransactionCreateReqBO;
import com.frank.cloud.module.pay.entity.convert.PayWalletTransactionConvert;
import com.frank.cloud.module.pay.entity.vo.PayWalletTransactionPageReqVO;
import com.frank.cloud.module.pay.framework.redis.PayNoRedisDAO;
import com.frank.cloud.module.pay.mapper.PayWalletTransactionMapper;
import com.frank.cloud.module.pay.service.PayWalletService;
import com.frank.cloud.module.pay.service.PayWalletTransactionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

@Service
@Slf4j
@Validated
public class PayWalletTransactionServiceImpl implements PayWalletTransactionService {

    /**
     * 钱包流水的 no 前缀
     */
    private static final String WALLET_NO_PREFIX = "W";

    @Resource
    private PayWalletTransactionMapper payWalletTransactionMapper;

    @Resource
    private PayNoRedisDAO noRedisDAO;

    @Resource
    private PayWalletService payWalletService;

    /**
     * 新增钱包流水
     *
     * @param bo 新增钱包流水请求
     * @return 钱包流水
     */
    @Override
    public PayWalletTransactionDO createWalletTransaction(WalletTransactionCreateReqBO bo) {
        PayWalletTransactionDO transaction = PayWalletTransactionConvert.INSTANCE.convert(bo).setNo(noRedisDAO.generate(WALLET_NO_PREFIX));
        payWalletTransactionMapper.insert(transaction);
        return transaction;
    }

    /**
     * 获取钱包流水
     *
     * @param bizId 业务 Id
     * @param type  业务类型
     * @return 钱包流水
     */
    @Override
    public PayWalletTransactionDO getWalletTransaction(String bizId, PayWalletBizTypeEnum type) {
        return payWalletTransactionMapper.selectByBiz(bizId, type.getType());
    }

    /**
     * 根据流水号，获取钱包流水
     *
     * @param no 钱包流水号
     * @return 钱包流水
     */
    @Override
    public PayWalletTransactionDO getWalletTransactionByNo(String no) {
        return payWalletTransactionMapper.selectByNo(no);
    }

    /**
     * 获取钱包流水分页列表
     *
     * @param pageVO 钱包流水分页请求
     * @return 钱包流水分页列表
     */
    @Override
    public PageResult<PayWalletTransactionDO> getWalletTransactionPage(PayWalletTransactionPageReqVO pageVO) {
        // 基于 userId + userType 查询钱包
        if (pageVO.getWalletId() == null && ObjectUtil.isAllNotEmpty(pageVO.getUserId(), pageVO.getUserType())) {
            PayWalletDO wallet = payWalletService.getOrCreateWallet(pageVO.getUserId(), pageVO.getUserType());
            if (wallet != null) {
                pageVO.setWalletId(wallet.getId());
            }
        }

        // 查询分页
        return payWalletTransactionMapper.selectPage(pageVO.getWalletId(), null, pageVO, null);
    }
}
