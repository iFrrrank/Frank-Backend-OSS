package com.frank.cloud.module.promotion.entity.convert;

import com.frank.cloud.module.promotion.entity.DiyTemplateDO;
import com.frank.cloud.module.promotion.entity.vo.DiyTemplateCreateReqVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface DiyTemplateConvert {

    DiyTemplateConvert INSTANCE = Mappers.getMapper(DiyTemplateConvert.class);

    DiyTemplateDO convert(DiyTemplateCreateReqVO bean);
}
