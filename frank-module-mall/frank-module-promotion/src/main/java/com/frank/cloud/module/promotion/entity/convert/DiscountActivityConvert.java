package com.frank.cloud.module.promotion.entity.convert;

import com.frank.cloud.module.promotion.entity.DiscountActivityDO;
import com.frank.cloud.module.promotion.entity.vo.DiscountActivityCreateReqVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface DiscountActivityConvert {

    DiscountActivityConvert INSTANCE = Mappers.getMapper(DiscountActivityConvert.class);

    DiscountActivityDO convert(DiscountActivityCreateReqVO bean);
}
