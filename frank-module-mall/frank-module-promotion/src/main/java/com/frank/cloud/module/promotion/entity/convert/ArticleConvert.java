package com.frank.cloud.module.promotion.entity.convert;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.ArticleDO;
import com.frank.cloud.module.promotion.entity.vo.ArticleCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.ArticleRespVO;
import com.frank.cloud.module.promotion.entity.vo.ArticleUpdateReqVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface ArticleConvert {

    ArticleConvert INSTANCE = Mappers.getMapper(ArticleConvert.class);

    ArticleDO convert(ArticleCreateReqVO bean);

    ArticleDO convert(ArticleUpdateReqVO bean);

    ArticleRespVO convert(ArticleDO bean);

    PageResult<ArticleRespVO> convertPage(PageResult<ArticleDO> page);
}
