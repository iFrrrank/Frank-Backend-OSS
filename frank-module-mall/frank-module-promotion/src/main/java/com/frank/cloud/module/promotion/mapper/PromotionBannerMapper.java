package com.frank.cloud.module.promotion.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.promotion.entity.PromotionBannerDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionBannerPageReqVO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PromotionBannerMapper extends BaseMapperX<PromotionBannerDO> {

    default PageResult<PromotionBannerDO> selectPage(PromotionBannerPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PromotionBannerDO>()
                .likeIfPresent(PromotionBannerDO::getTitle, reqVO.getTitle())
                .eqIfPresent(PromotionBannerDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(PromotionBannerDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(PromotionBannerDO::getSort));
    }
}
