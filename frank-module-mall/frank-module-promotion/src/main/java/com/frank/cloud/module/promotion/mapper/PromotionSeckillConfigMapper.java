package com.frank.cloud.module.promotion.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.promotion.entity.PromotionSeckillConfigDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionSeckillConfigPageReqVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface PromotionSeckillConfigMapper extends BaseMapperX<PromotionSeckillConfigDO> {

    default List<PromotionSeckillConfigDO> selectListByStatus(Integer status) {
        return selectList(PromotionSeckillConfigDO::getStatus, status);
    }

    default PageResult<PromotionSeckillConfigDO> selectPage(PromotionSeckillConfigPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PromotionSeckillConfigDO>()
                .likeIfPresent(PromotionSeckillConfigDO::getName, reqVO.getName())
                .eqIfPresent(PromotionSeckillConfigDO::getStatus, reqVO.getStatus())
                .orderByAsc(PromotionSeckillConfigDO::getStartTime));
    }
}
