package com.frank.cloud.module.promotion.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.promotion.entity.PromotionArticleCategoryDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionArticleCategoryPageReqVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface PromotionArticleCategoryMapper extends BaseMapperX<PromotionArticleCategoryDO> {

    default List<PromotionArticleCategoryDO> selectListByStatus(Integer status) {
        return selectList(PromotionArticleCategoryDO::getStatus, status);
    }

    default PageResult<PromotionArticleCategoryDO> selectPage(PromotionArticleCategoryPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PromotionArticleCategoryDO>()
                .likeIfPresent(PromotionArticleCategoryDO::getName, reqVO.getName())
                .eqIfPresent(PromotionArticleCategoryDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(PromotionArticleCategoryDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(PromotionArticleCategoryDO::getSort));
    }
}
