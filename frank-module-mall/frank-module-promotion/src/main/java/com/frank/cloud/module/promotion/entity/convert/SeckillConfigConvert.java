package com.frank.cloud.module.promotion.entity.convert;

import com.frank.cloud.module.promotion.entity.SeckillConfigDO;
import com.frank.cloud.module.promotion.entity.vo.SeckillConfigCreateReqVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface SeckillConfigConvert {

    SeckillConfigConvert INSTANCE = Mappers.getMapper(SeckillConfigConvert.class);

    SeckillConfigDO convert(SeckillConfigCreateReqVO bean);
}
