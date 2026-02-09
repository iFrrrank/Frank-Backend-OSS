package com.frank.cloud.module.promotion.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.promotion.entity.PromotionCombinationActivityDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionCombinationActivityPageReqVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface PromotionCombinationActivityMapper extends BaseMapperX<PromotionCombinationActivityDO> {

    default List<PromotionCombinationActivityDO> selectListByStatus(Integer status) {
        return selectList(PromotionCombinationActivityDO::getStatus, status);
    }

    default PageResult<PromotionCombinationActivityDO> selectPage(PromotionCombinationActivityPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PromotionCombinationActivityDO>()
                .likeIfPresent(PromotionCombinationActivityDO::getName, reqVO.getName())
                .eqIfPresent(PromotionCombinationActivityDO::getStatus, reqVO.getStatus())
                .orderByDesc(PromotionCombinationActivityDO::getId));
    }
}
