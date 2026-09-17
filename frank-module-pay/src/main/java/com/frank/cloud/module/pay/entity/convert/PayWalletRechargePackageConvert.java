package com.frank.cloud.module.pay.entity.convert;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.pay.entity.PayWalletRechargePackageDO;
import com.frank.cloud.module.pay.entity.vo.WalletRechargePackageCreateReqVO;
import com.frank.cloud.module.pay.entity.vo.WalletRechargePackageRespVO;
import com.frank.cloud.module.pay.entity.vo.WalletRechargePackageUpdateReqVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface PayWalletRechargePackageConvert {

    PayWalletRechargePackageConvert INSTANCE = Mappers.getMapper(PayWalletRechargePackageConvert.class);

    PayWalletRechargePackageDO convert(WalletRechargePackageCreateReqVO bean);

    PayWalletRechargePackageDO convert(WalletRechargePackageUpdateReqVO bean);

    WalletRechargePackageRespVO convert(PayWalletRechargePackageDO bean);

    PageResult<WalletRechargePackageRespVO> convertPage(PageResult<PayWalletRechargePackageDO> page);
}
