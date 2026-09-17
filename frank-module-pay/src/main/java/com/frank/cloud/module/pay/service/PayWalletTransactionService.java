package com.frank.cloud.module.pay.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.enums.PayWalletBizTypeEnum;
import com.frank.cloud.module.pay.entity.PayWalletTransactionDO;
import com.frank.cloud.module.pay.entity.bo.WalletTransactionCreateReqBO;
import com.frank.cloud.module.pay.entity.vo.PayWalletTransactionPageReqVO;

import javax.validation.Valid;

public interface PayWalletTransactionService {

    /**
     * 新增钱包流水
     *
     * @param bo 新增钱包流水请求
     * @return 钱包流水
     */
    PayWalletTransactionDO createWalletTransaction(@Valid WalletTransactionCreateReqBO bo);

    /**
     * 获取钱包流水
     *
     * @param bizId 业务 Id
     * @param type  业务类型
     * @return 钱包流水
     */
    PayWalletTransactionDO getWalletTransaction(String bizId, PayWalletBizTypeEnum type);

    /**
     * 根据流水号，获取钱包流水
     *
     * @param no 钱包流水号
     * @return 钱包流水
     */
    PayWalletTransactionDO getWalletTransactionByNo(String no);

    /**
     * 获取钱包流水分页列表
     *
     * @param pageReqVO 钱包流水分页请求
     * @return 钱包流水分页列表
     */
    PageResult<PayWalletTransactionDO> getWalletTransactionPage(PayWalletTransactionPageReqVO pageReqVO);
}
