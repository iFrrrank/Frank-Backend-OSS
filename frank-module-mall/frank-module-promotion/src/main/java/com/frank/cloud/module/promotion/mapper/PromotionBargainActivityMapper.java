package com.frank.cloud.module.promotion.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.promotion.entity.PromotionBargainActivityDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionBargainActivityPageReqVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface PromotionBargainActivityMapper extends BaseMapperX<PromotionBargainActivityDO> {

    default List<PromotionBargainActivityDO> selectListByStatus(Integer status) {
        return selectList(PromotionBargainActivityDO::getStatus, status);
    }

    default PageResult<PromotionBargainActivityDO> selectPage(PromotionBargainActivityPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PromotionBargainActivityDO>()
                .likeIfPresent(PromotionBargainActivityDO::getName, reqVO.getName())
                .eqIfPresent(PromotionBargainActivityDO::getStatus, reqVO.getStatus())
                .orderByDesc(PromotionBargainActivityDO::getId));
    }
}
