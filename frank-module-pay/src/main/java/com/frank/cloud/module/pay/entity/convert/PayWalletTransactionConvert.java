package com.frank.cloud.module.pay.entity.convert;

import com.frank.cloud.module.pay.entity.PayWalletTransactionDO;
import com.frank.cloud.module.pay.entity.bo.WalletTransactionCreateReqBO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface PayWalletTransactionConvert {

    PayWalletTransactionConvert INSTANCE = Mappers.getMapper(PayWalletTransactionConvert.class);

    PayWalletTransactionDO convert(WalletTransactionCreateReqBO bean);
}
