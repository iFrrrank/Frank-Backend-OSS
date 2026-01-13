package com.frank.cloud.module.trade.entity.convert;

import com.frank.cloud.module.trade.entity.TradeOrderLogDO;
import com.frank.cloud.module.trade.entity.bo.TradeOrderLogCreateReqBO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface TradeOrderLogConvert {

    TradeOrderLogConvert INSTANCE = Mappers.getMapper(TradeOrderLogConvert.class);

    TradeOrderLogDO convert(TradeOrderLogCreateReqBO bean);
}
