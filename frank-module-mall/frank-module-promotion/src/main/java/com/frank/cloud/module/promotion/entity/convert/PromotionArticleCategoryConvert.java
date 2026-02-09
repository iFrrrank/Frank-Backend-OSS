package com.frank.cloud.module.promotion.entity.convert;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.PromotionArticleCategoryDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionArticleCategoryCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionArticleCategoryRespVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionArticleCategorySimpleRespVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionArticleCategoryUpdateReqVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface PromotionArticleCategoryConvert {

    PromotionArticleCategoryConvert INSTANCE = Mappers.getMapper(PromotionArticleCategoryConvert.class);

    PromotionArticleCategoryDO convert(PromotionArticleCategoryCreateReqVO bean);

    PromotionArticleCategoryDO convert(PromotionArticleCategoryUpdateReqVO bean);

    PromotionArticleCategoryRespVO convert(PromotionArticleCategoryDO bean);

    List<PromotionArticleCategorySimpleRespVO> convertList(List<PromotionArticleCategoryDO> list);

    PageResult<PromotionArticleCategoryRespVO> convertPage(PageResult<PromotionArticleCategoryDO> page);
}
