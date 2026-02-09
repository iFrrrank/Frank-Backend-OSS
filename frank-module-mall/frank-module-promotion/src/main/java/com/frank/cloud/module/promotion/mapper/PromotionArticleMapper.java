package com.frank.cloud.module.promotion.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.promotion.entity.PromotionArticleDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionArticlePageReqVO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PromotionArticleMapper extends BaseMapperX<PromotionArticleDO> {

    default PageResult<PromotionArticleDO> selectPage(PromotionArticlePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PromotionArticleDO>()
                .eqIfPresent(PromotionArticleDO::getCategoryId, reqVO.getCategoryId())
                .eqIfPresent(PromotionArticleDO::getTitle, reqVO.getTitle())
                .eqIfPresent(PromotionArticleDO::getAuthor, reqVO.getAuthor())
                .eqIfPresent(PromotionArticleDO::getStatus, reqVO.getStatus())
                .eqIfPresent(PromotionArticleDO::getSpuId, reqVO.getSpuId())
                .eqIfPresent(PromotionArticleDO::getRecommendHot, reqVO.getRecommendHot())
                .eqIfPresent(PromotionArticleDO::getRecommendBanner, reqVO.getRecommendBanner())
                .betweenIfPresent(PromotionArticleDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(PromotionArticleDO::getId));
    }
}
