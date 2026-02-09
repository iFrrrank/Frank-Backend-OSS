package com.frank.cloud.module.promotion.entity.convert;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.PromotionDiyPageDO;
import com.frank.cloud.module.promotion.entity.PromotionDiyTemplateDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiyTemplateCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiyTemplatePropertyRespVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiyTemplatePropertyUpdateRequestVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiyTemplateRespVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiyTemplateUpdateReqVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface PromotionDiyTemplateConvert {

    PromotionDiyTemplateConvert INSTANCE = Mappers.getMapper(PromotionDiyTemplateConvert.class);

    PromotionDiyTemplateDO convert(PromotionDiyTemplateCreateReqVO bean);

    PromotionDiyTemplateDO convert(PromotionDiyTemplateUpdateReqVO bean);

    PromotionDiyTemplateRespVO convert(PromotionDiyTemplateDO bean);

    PromotionDiyTemplateDO convert(PromotionDiyTemplatePropertyUpdateRequestVO updateReqVO);

    PageResult<PromotionDiyTemplateRespVO> convertPage(PageResult<PromotionDiyTemplateDO> page);

    PromotionDiyTemplatePropertyRespVO convertPropertyVo(PromotionDiyTemplateDO diyTemplate, List<PromotionDiyPageDO> pages);
}
