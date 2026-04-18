package com.frank.cloud.module.trade.entity.convert;

import com.frank.cloud.module.trade.entity.TradeConfigDO;
import com.frank.cloud.module.trade.entity.vo.TradeConfigRespVO;
import com.frank.cloud.module.trade.entity.vo.TradeConfigSaveReqVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**
 * 交易中心配置 Convert
 */
@Mapper
public interface TradeConfigConvert {

    TradeConfigConvert INSTANCE = Mappers.getMapper(TradeConfigConvert.class);

    TradeConfigDO convert(TradeConfigSaveReqVO bean);

    TradeConfigRespVO convert(TradeConfigDO bean);
}
