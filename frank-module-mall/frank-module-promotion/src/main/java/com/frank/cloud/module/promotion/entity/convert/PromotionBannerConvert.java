package com.frank.cloud.module.promotion.entity.convert;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.PromotionBannerDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionBannerCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionBannerRespVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionBannerUpdateReqVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface PromotionBannerConvert {

    PromotionBannerConvert INSTANCE = Mappers.getMapper(PromotionBannerConvert.class);

    PromotionBannerDO convert(PromotionBannerCreateReqVO createReqVO);

    PromotionBannerDO convert(PromotionBannerUpdateReqVO updateReqVO);

    PromotionBannerRespVO convert(PromotionBannerDO banner);

    PageResult<PromotionBannerRespVO> convertPage(PageResult<PromotionBannerDO> pageResult);
}
