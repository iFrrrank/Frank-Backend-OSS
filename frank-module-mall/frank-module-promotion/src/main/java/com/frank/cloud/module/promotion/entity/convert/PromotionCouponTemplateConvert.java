package com.frank.cloud.module.promotion.entity.convert;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.PromotionCouponTemplateDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionCouponTemplateCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionCouponTemplateRespVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionCouponTemplateUpdateReqVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface PromotionCouponTemplateConvert {

    PromotionCouponTemplateConvert INSTANCE = Mappers.getMapper(PromotionCouponTemplateConvert.class);

    PromotionCouponTemplateDO convert(PromotionCouponTemplateCreateReqVO bean);

    PromotionCouponTemplateDO convert(PromotionCouponTemplateUpdateReqVO bean);

    PromotionCouponTemplateRespVO convert(PromotionCouponTemplateDO bean);

    List<PromotionCouponTemplateRespVO> convertList(List<PromotionCouponTemplateDO> list);

    PageResult<PromotionCouponTemplateRespVO> convertPage(PageResult<PromotionCouponTemplateDO> page);
}
