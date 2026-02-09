package com.frank.cloud.module.promotion.mapper;

import cn.hutool.core.util.ObjectUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.promotion.entity.PromotionSeckillActivityDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionSeckillActivityPageReqVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface PromotionSeckillActivityMapper extends BaseMapperX<PromotionSeckillActivityDO> {

    default List<PromotionSeckillActivityDO> selectListBySpuIdAndStatus(Long spuId, Integer status) {
        return selectList(PromotionSeckillActivityDO::getSpuId, spuId, PromotionSeckillActivityDO::getStatus, status);
    }

    default PageResult<PromotionSeckillActivityDO> selectPage(PromotionSeckillActivityPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PromotionSeckillActivityDO>()
                .likeIfPresent(PromotionSeckillActivityDO::getName, reqVO.getName())
                .eqIfPresent(PromotionSeckillActivityDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(PromotionSeckillActivityDO::getCreateTime, reqVO.getCreateTime())
                .apply(ObjectUtil.isNotNull(reqVO.getConfigId()), "FIND_IN_SET(" + reqVO.getConfigId() + ", config_ids) > 0")
                .orderByDesc(PromotionSeckillActivityDO::getId));
    }
}
