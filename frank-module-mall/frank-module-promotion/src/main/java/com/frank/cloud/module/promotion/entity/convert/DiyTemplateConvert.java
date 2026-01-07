package com.frank.cloud.module.promotion.entity.convert;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.DiyPageDO;
import com.frank.cloud.module.promotion.entity.DiyTemplateDO;
import com.frank.cloud.module.promotion.entity.vo.DiyTemplateCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.DiyTemplatePropertyRespVO;
import com.frank.cloud.module.promotion.entity.vo.DiyTemplatePropertyUpdateRequestVO;
import com.frank.cloud.module.promotion.entity.vo.DiyTemplateRespVO;
import com.frank.cloud.module.promotion.entity.vo.DiyTemplateUpdateReqVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface DiyTemplateConvert {

    DiyTemplateConvert INSTANCE = Mappers.getMapper(DiyTemplateConvert.class);

    DiyTemplateDO convert(DiyTemplateCreateReqVO bean);

    DiyTemplateDO convert(DiyTemplateUpdateReqVO bean);

    DiyTemplateRespVO convert(DiyTemplateDO bean);

    DiyTemplateDO convert(DiyTemplatePropertyUpdateRequestVO updateReqVO);

    PageResult<DiyTemplateRespVO> convertPage(PageResult<DiyTemplateDO> page);

    DiyTemplatePropertyRespVO convertPropertyVo(DiyTemplateDO diyTemplate, List<DiyPageDO> pages);
}
