package com.frank.cloud.module.promotion.entity.convert;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.ArticleCategoryDO;
import com.frank.cloud.module.promotion.entity.vo.ArticleCategoryCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.ArticleCategoryRespVO;
import com.frank.cloud.module.promotion.entity.vo.ArticleCategorySimpleRespVO;
import com.frank.cloud.module.promotion.entity.vo.ArticleCategoryUpdateReqVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface ArticleCategoryConvert {

    ArticleCategoryConvert INSTANCE = Mappers.getMapper(ArticleCategoryConvert.class);

    ArticleCategoryDO convert(ArticleCategoryCreateReqVO bean);

    ArticleCategoryDO convert(ArticleCategoryUpdateReqVO bean);

    ArticleCategoryRespVO convert(ArticleCategoryDO bean);

    List<ArticleCategorySimpleRespVO> convertList(List<ArticleCategoryDO> list);

    PageResult<ArticleCategoryRespVO> convertPage(PageResult<ArticleCategoryDO> page);
}
