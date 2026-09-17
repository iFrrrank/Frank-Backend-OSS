package com.frank.cloud.module.pay.entity.convert;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.pay.entity.PayWalletDO;
import com.frank.cloud.module.pay.entity.vo.PayWalletRespVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface PayWalletConvert {

    PayWalletConvert INSTANCE = Mappers.getMapper(PayWalletConvert.class);

    PayWalletRespVO convert02(PayWalletDO bean);

    PageResult<PayWalletRespVO> convertPage(PageResult<PayWalletDO> page);
}
