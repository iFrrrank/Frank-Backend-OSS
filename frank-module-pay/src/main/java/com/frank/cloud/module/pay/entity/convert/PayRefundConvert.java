package com.frank.cloud.module.pay.entity.convert;

import com.frank.cloud.module.api.dto.PayRefundCreateReqDTO;
import com.frank.cloud.module.pay.entity.PayRefundDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface PayRefundConvert {

    PayRefundConvert INSTANCE = Mappers.getMapper(PayRefundConvert.class);

    PayRefundDO convert(PayRefundCreateReqDTO bean);
}
