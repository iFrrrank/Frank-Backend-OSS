package com.frank.cloud.module.pay.service.impl;

import cn.hutool.core.lang.Assert;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.date.DateUtils;
import com.frank.cloud.module.enums.PayWalletBizTypeEnum;
import com.frank.cloud.module.pay.entity.PayOrderExtensionDO;
import com.frank.cloud.module.pay.entity.PayRefundDO;
import com.frank.cloud.module.pay.entity.PayWalletDO;
import com.frank.cloud.module.pay.entity.PayWalletTransactionDO;
import com.frank.cloud.module.pay.entity.bo.WalletTransactionCreateReqBO;
import com.frank.cloud.module.pay.entity.vo.PayWalletPageReqVO;
import com.frank.cloud.module.pay.framework.redis.PayWalletLockRedisDAO;
import com.frank.cloud.module.pay.mapper.PayWalletMapper;
import com.frank.cloud.module.pay.service.PayOrderService;
import com.frank.cloud.module.pay.service.PayRefundService;
import com.frank.cloud.module.pay.service.PayWalletService;
import com.frank.cloud.module.pay.service.PayWalletTransactionService;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDateTime;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PAY_ORDER_EXTENSION_NOT_FOUND;
import static com.frank.cloud.module.constants.ErrorCodeConstants.REFUND_NOT_FOUND;
import static com.frank.cloud.module.constants.ErrorCodeConstants.WALLET_BALANCE_NOT_ENOUGH;
import static com.frank.cloud.module.constants.ErrorCodeConstants.WALLET_FREEZE_PRICE_NOT_ENOUGH;
import static com.frank.cloud.module.constants.ErrorCodeConstants.WALLET_NOT_FOUND;
import static com.frank.cloud.module.constants.ErrorCodeConstants.WALLET_REFUND_EXIST;
import static com.frank.cloud.module.constants.ErrorCodeConstants.WALLET_TRANSACTION_NOT_FOUND;
import static com.frank.cloud.module.enums.PayWalletBizTypeEnum.PAYMENT;
import static com.frank.cloud.module.enums.PayWalletBizTypeEnum.PAYMENT_REFUND;

@Service
@Slf4j
public class PayWalletServiceImpl implements PayWalletService {

    @Resource
    private PayWalletMapper walletMapper;

    /**
     * 通知超时时间，单位：毫秒
     */
    public static final long UPDATE_TIMEOUT_MILLIS = 120 * DateUtils.SECOND_MILLIS;

    @Resource
    @Lazy
    private PayOrderService orderService;

    @Resource
    private PayWalletLockRedisDAO lockRedisDAO;

    @Resource
    @Lazy
    private PayWalletTransactionService walletTransactionService;

    @Resource
    @Lazy
    private PayRefundService refundService;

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

    /**
     * 获取钱包详情
     *
     * @param walletId 钱包 Id
     */
    @Override
    public PayWalletDO getWallet(Long walletId) {
        return walletMapper.selectById(walletId);
    }

    /**
     * 钱包订单支付
     *
     * @param walletId   钱包 Id
     * @param outTradeNo 外部订单号
     * @param price      金额
     * @return 钱包余额
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public PayWalletTransactionDO orderPay(Long walletId, String outTradeNo, Integer price) {
        // 1. 判断支付交易拓展单是否存
        PayOrderExtensionDO orderExtension = orderService.getOrderExtensionByNo(outTradeNo);
        if (orderExtension == null) {
            throw exception(PAY_ORDER_EXTENSION_NOT_FOUND);
        }
        PayWalletDO wallet = walletMapper.selectById(walletId);
        // 2. 扣减余额
        return reduceWalletBalance(wallet.getId(), orderExtension.getOrderId(), PAYMENT, price);
    }

    /**
     * 扣减钱包余额
     *
     * @param walletId 钱包 Id
     * @param bizId    业务关联 Id
     * @param bizType  业务关联分类
     * @param price    扣减金额
     * @return 钱包流水
     */
    @Override
    @SneakyThrows
    @Transactional(rollbackFor = Exception.class)
    public PayWalletTransactionDO reduceWalletBalance(Long walletId, Long bizId, PayWalletBizTypeEnum bizType, Integer price) {
        // 1. 获取钱包
        PayWalletDO payWallet = getWallet(walletId);
        if (payWallet == null) {
            log.error("[reduceWalletBalance][用户钱包({})不存在]", walletId);
            throw exception(WALLET_NOT_FOUND);
        }

        // 2. 加锁，更新钱包余额（目的：避免钱包流水的并发更新时，余额变化不连贯）
        return lockRedisDAO.lock(walletId, UPDATE_TIMEOUT_MILLIS, () -> {
            // 2. 扣除余额
            int updateCounts;
            switch (bizType) {
                case PAYMENT: {
                    updateCounts = walletMapper.updateWhenConsumption(payWallet.getId(), price);
                    break;
                }
                case RECHARGE_REFUND: {
                    updateCounts = walletMapper.updateWhenRechargeRefund(payWallet.getId(), price);
                    break;
                }
                default: {
                    // TODO：其它类型待实现
                    throw new UnsupportedOperationException("待实现");
                }
            }
            if (updateCounts == 0) {
                throw exception(WALLET_BALANCE_NOT_ENOUGH);
            }

            // 3. 生成钱包流水
            Integer afterBalance = payWallet.getBalance() - price;
            WalletTransactionCreateReqBO bo = new WalletTransactionCreateReqBO().setWalletId(payWallet.getId())
                    .setPrice(-price).setBalance(afterBalance).setBizId(String.valueOf(bizId))
                    .setBizType(bizType.getType()).setTitle(bizType.getDescription());
            return walletTransactionService.createWalletTransaction(bo);
        });
    }

    /**
     * 钱包订单支付退款
     *
     * @param outRefundNo 外部退款号
     * @param refundPrice 退款金额
     * @param reason      退款原因
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public PayWalletTransactionDO orderRefund(String outRefundNo, Integer refundPrice, String reason) {
        // 1.1 判断退款单是否存在
        PayRefundDO payRefund = refundService.getRefundByNo(outRefundNo);
        if (payRefund == null) {
            throw exception(REFUND_NOT_FOUND);
        }
        // 1.2 校验是否可以退款
        Long walletId = validateWalletCanRefund(payRefund.getId(), payRefund.getChannelOrderNo());
        PayWalletDO wallet = walletMapper.selectById(walletId);
        Assert.notNull(wallet, "钱包 {} 不存在", walletId);

        // 2. 增加余额
        return addWalletBalance(walletId, String.valueOf(payRefund.getId()), PAYMENT_REFUND, refundPrice);
    }

    /**
     * 校验是否可以退款
     *
     * @param refundId    支付退款单 Id
     * @param walletPayNo 钱包支付编号
     */
    private Long validateWalletCanRefund(Long refundId, String walletPayNo) {
        // 1. 校验钱包支付交易存在
        PayWalletTransactionDO walletTransaction = walletTransactionService.getWalletTransactionByNo(walletPayNo);
        if (walletTransaction == null) {
            throw exception(WALLET_TRANSACTION_NOT_FOUND);
        }
        // 2. 校验退款是否存在
        PayWalletTransactionDO refundTransaction = walletTransactionService.getWalletTransaction(String.valueOf(refundId), PAYMENT_REFUND);
        if (refundTransaction != null) {
            throw exception(WALLET_REFUND_EXIST);
        }
        return walletTransaction.getWalletId();
    }

    /**
     * 增加钱包余额
     *
     * @param walletId 钱包 Id
     * @param bizId    业务关联 Id
     * @param bizType  业务关联分类
     * @param price    增加金额
     * @return 钱包流水
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @SneakyThrows
    public PayWalletTransactionDO addWalletBalance(Long walletId, String bizId, PayWalletBizTypeEnum bizType, Integer price) {
        // 1. 获取钱包
        PayWalletDO payWallet = getWallet(walletId);
        if (payWallet == null) {
            log.error("[addWalletBalance][用户钱包({})不存在]", walletId);
            throw exception(WALLET_NOT_FOUND);
        }

        // 2. 加锁，更新钱包余额（目的：避免钱包流水的并发更新时，余额变化不连贯）
        return lockRedisDAO.lock(walletId, UPDATE_TIMEOUT_MILLIS, () -> {
            // 3. 更新钱包金额
            switch (bizType) {
                case PAYMENT_REFUND: { // 退款更新
                    walletMapper.updateWhenConsumptionRefund(payWallet.getId(), price);
                    break;
                }
                case RECHARGE: { // 充值更新
                    walletMapper.updateWhenRecharge(payWallet.getId(), price);
                    break;
                }
                case UPDATE_BALANCE: // 更新余额
                case TRANSFER: // 分佣提现
                    walletMapper.updateWhenAdd(payWallet.getId(), price);
                    break;
                default: {
                    throw new UnsupportedOperationException("待实现：" + bizType);
                }
            }

            // 4. 生成钱包流水
            WalletTransactionCreateReqBO transactionCreateReqBO = new WalletTransactionCreateReqBO()
                    .setWalletId(payWallet.getId()).setPrice(price).setBalance(payWallet.getBalance() + price)
                    .setBizId(bizId).setBizType(bizType.getType()).setTitle(bizType.getDescription());
            return walletTransactionService.createWalletTransaction(transactionCreateReqBO);
        });
    }

    /**
     * 获取会员钱包分页列表
     *
     * @param pageVO 会员钱包分页请求
     * @return 会员钱包分页列表
     */
    @Override
    public PageResult<PayWalletDO> getWalletPage(PayWalletPageReqVO pageVO) {
        return walletMapper.selectPage(pageVO);
    }

    /**
     * 冻结钱包部分余额
     *
     * @param id          钱包 Id
     * @param freezePrice 冻结金额
     */
    @Override
    public void freezePrice(Long id, Integer freezePrice) {
        int updateCounts = walletMapper.freezePrice(id, freezePrice);
        if (updateCounts == 0) {
            throw exception(WALLET_BALANCE_NOT_ENOUGH);
        }
    }

    /**
     * 解冻钱包部分余额
     *
     * @param id            钱包 Id
     * @param unfreezePrice 解冻金额
     */
    @Override
    public void unfreezePrice(Long id, Integer unfreezePrice) {
        int updateCounts = walletMapper.unFreezePrice(id, unfreezePrice);
        if (updateCounts == 0) {
            throw exception(WALLET_FREEZE_PRICE_NOT_ENOUGH);
        }
    }
}
