package com.frank.cloud.module.trade.entity.convert;

import com.frank.cloud.module.trade.entity.AfterSaleLogDO;
import com.frank.cloud.module.trade.entity.bo.AfterSaleLogCreateReqBO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AfterSaleLogConvert {

    AfterSaleLogConvert INSTANCE = Mappers.getMapper(AfterSaleLogConvert.class);

    AfterSaleLogDO convert(AfterSaleLogCreateReqBO bean);
}
