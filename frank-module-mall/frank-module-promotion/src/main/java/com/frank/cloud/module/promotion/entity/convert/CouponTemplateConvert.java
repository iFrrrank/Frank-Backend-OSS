package com.frank.cloud.module.promotion.entity.convert;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.CouponTemplateDO;
import com.frank.cloud.module.promotion.entity.vo.CouponTemplateCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.CouponTemplateRespVO;
import com.frank.cloud.module.promotion.entity.vo.CouponTemplateUpdateReqVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface CouponTemplateConvert {

    CouponTemplateConvert INSTANCE = Mappers.getMapper(CouponTemplateConvert.class);

    CouponTemplateDO convert(CouponTemplateCreateReqVO bean);

    CouponTemplateDO convert(CouponTemplateUpdateReqVO bean);

    CouponTemplateRespVO convert(CouponTemplateDO bean);

    List<CouponTemplateRespVO> convertList(List<CouponTemplateDO> list);

    PageResult<CouponTemplateRespVO> convertPage(PageResult<CouponTemplateDO> page);
}
