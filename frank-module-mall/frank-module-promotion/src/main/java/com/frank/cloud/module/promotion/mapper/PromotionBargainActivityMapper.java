package com.frank.cloud.module.promotion.mapper;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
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

    /**
     * 更新砍价活动库存
     *
     * @param id    砍价活动 Id
     * @param count 扣减的库存数量
     * @return 影响的行数
     */
    default int updateStock(Long id, int count) {
        // 情况一：增加库存
        if (count > 0) {
            return update(null, new LambdaUpdateWrapper<PromotionBargainActivityDO>()
                    .eq(PromotionBargainActivityDO::getId, id)
                    .setSql("stock = stock + " + count));
        }
        // 情况二：扣减库存
        count = -count; // 取正
        return update(null, new LambdaUpdateWrapper<PromotionBargainActivityDO>()
                .eq(PromotionBargainActivityDO::getId, id)
                .ge(PromotionBargainActivityDO::getStock, count)
                .setSql("stock = stock - " + count));
    }
}
