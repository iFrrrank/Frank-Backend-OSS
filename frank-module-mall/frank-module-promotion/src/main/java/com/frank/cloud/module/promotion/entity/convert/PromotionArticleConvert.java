package com.frank.cloud.module.promotion.entity.convert;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.PromotionArticleDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionArticleCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionArticleRespVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionArticleUpdateReqVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface PromotionArticleConvert {

    PromotionArticleConvert INSTANCE = Mappers.getMapper(PromotionArticleConvert.class);

    PromotionArticleDO convert(PromotionArticleCreateReqVO bean);

    PromotionArticleDO convert(PromotionArticleUpdateReqVO bean);

    PromotionArticleRespVO convert(PromotionArticleDO bean);

    PageResult<PromotionArticleRespVO> convertPage(PageResult<PromotionArticleDO> page);
}
