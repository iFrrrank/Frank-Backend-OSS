package com.frank.cloud.module.pay.mapper;

import com.frank.cloud.framework.common.pojo.PageParam;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.enums.PayWalletTransactionTypeEnum;
import com.frank.cloud.module.pay.entity.PayWalletTransactionDO;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;
import java.util.Objects;

@Mapper
public interface PayWalletTransactionMapper extends BaseMapperX<PayWalletTransactionDO> {

    default PayWalletTransactionDO selectByBiz(String bizId, Integer bizType) {
        return selectOne(PayWalletTransactionDO::getBizId, bizId, PayWalletTransactionDO::getBizType, bizType);
    }

    default PayWalletTransactionDO selectByNo(String no) {
        return selectOne(PayWalletTransactionDO::getNo, no);
    }

    default PageResult<PayWalletTransactionDO> selectPage(Long walletId, Integer type, PageParam pageParam, LocalDateTime[] createTime) {
        LambdaQueryWrapperX<PayWalletTransactionDO> query = new LambdaQueryWrapperX<PayWalletTransactionDO>().eqIfPresent(PayWalletTransactionDO::getWalletId, walletId);
        if (Objects.equals(type, PayWalletTransactionTypeEnum.INCOME.getType())) {
            query.gt(PayWalletTransactionDO::getPrice, 0);
        } else if (Objects.equals(type, PayWalletTransactionTypeEnum.EXPENSE.getType())) {
            query.lt(PayWalletTransactionDO::getPrice, 0);
        }
        query.betweenIfPresent(PayWalletTransactionDO::getCreateTime, createTime);
        query.orderByDesc(PayWalletTransactionDO::getId);
        return selectPage(pageParam, query);
    }
}
