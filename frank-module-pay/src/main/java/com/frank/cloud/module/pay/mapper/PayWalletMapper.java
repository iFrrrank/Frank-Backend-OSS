package com.frank.cloud.module.pay.mapper;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.module.pay.entity.PayWalletDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PayWalletMapper extends BaseMapperX<PayWalletDO> {

    default PayWalletDO selectByUserIdAndType(Long userId, Integer userType) {
        return selectOne(PayWalletDO::getUserId, userId, PayWalletDO::getUserType, userType);
    }

    /**
     * 当消费时候，更新钱包
     *
     * @param price 消费金额
     * @param id    钱包 Id
     */
    default int updateWhenConsumption(Long id, Integer price) {
        LambdaUpdateWrapper<PayWalletDO> lambdaUpdateWrapper = new LambdaUpdateWrapper<PayWalletDO>()
                .setSql(" balance = balance - " + price + ", total_expense = total_expense + " + price)
                .eq(PayWalletDO::getId, id).ge(PayWalletDO::getBalance, price); // CAS 逻辑
        return update(null, lambdaUpdateWrapper);
    }

    /**
     * 当充值/退款时，更新钱包
     *
     * @param id    钱包 Id
     * @param price 充值/退款金额
     */
    default int updateWhenRechargeRefund(Long id, Integer price) {
        LambdaUpdateWrapper<PayWalletDO> lambdaUpdateWrapper = new LambdaUpdateWrapper<PayWalletDO>()
                .setSql(" freeze_price = freeze_price - " + price + ", total_recharge = total_recharge - " + price)
                .eq(PayWalletDO::getId, id).ge(PayWalletDO::getFreezePrice, price)
                .ge(PayWalletDO::getTotalRecharge, price); // CAS 逻辑
        return update(null, lambdaUpdateWrapper);
    }

    /**
     * 当消费/退款时候，更新钱包
     *
     * @param id    钱包 Id
     * @param price 消费金额
     */
    default void updateWhenConsumptionRefund(Long id, Integer price) {
        LambdaUpdateWrapper<PayWalletDO> lambdaUpdateWrapper = new LambdaUpdateWrapper<PayWalletDO>()
                .setSql(" balance = balance + " + price + ", total_expense = total_expense - " + price)
                .eq(PayWalletDO::getId, id);
        update(null, lambdaUpdateWrapper);
    }

    /**
     * 当充值的时候，更新钱包
     *
     * @param id    钱包 Id
     * @param price 充值金额
     */
    default void updateWhenRecharge(Long id, Integer price) {
        LambdaUpdateWrapper<PayWalletDO> lambdaUpdateWrapper = new LambdaUpdateWrapper<PayWalletDO>()
                .setSql(" balance = balance + " + price + ", total_recharge = total_recharge + " + price)
                .eq(PayWalletDO::getId, id);
        update(null, lambdaUpdateWrapper);
    }

    /**
     * 增加余额的时候，更新钱包
     *
     * @param id    钱包 Id
     * @param price 钱包金额
     */
    default void updateWhenAdd(Long id, Integer price) {
        LambdaUpdateWrapper<PayWalletDO> lambdaUpdateWrapper = new LambdaUpdateWrapper<PayWalletDO>()
                .setSql(" balance = balance + " + price)
                .eq(PayWalletDO::getId, id);
        update(null, lambdaUpdateWrapper);
    }
}
