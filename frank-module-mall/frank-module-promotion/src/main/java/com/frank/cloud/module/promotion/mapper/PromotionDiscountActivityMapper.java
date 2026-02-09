package com.frank.cloud.module.promotion.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.promotion.entity.PromotionDiscountActivityDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiscountActivityPageReqVO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PromotionDiscountActivityMapper extends BaseMapperX<PromotionDiscountActivityDO> {

    default PageResult<PromotionDiscountActivityDO> selectPage(PromotionDiscountActivityPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PromotionDiscountActivityDO>()
                .likeIfPresent(PromotionDiscountActivityDO::getName, reqVO.getName())
                .eqIfPresent(PromotionDiscountActivityDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(PromotionDiscountActivityDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(PromotionDiscountActivityDO::getId));
    }
}
