package com.frank.cloud.module.promotion.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.promotion.entity.PromotionRewardActivityDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionRewardActivityPageReqVO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PromotionRewardActivityMapper extends BaseMapperX<PromotionRewardActivityDO> {

    default PageResult<PromotionRewardActivityDO> selectPage(PromotionRewardActivityPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PromotionRewardActivityDO>()
                .likeIfPresent(PromotionRewardActivityDO::getName, reqVO.getName())
                .eqIfPresent(PromotionRewardActivityDO::getStatus, reqVO.getStatus())
                .orderByDesc(PromotionRewardActivityDO::getId));
    }
}
