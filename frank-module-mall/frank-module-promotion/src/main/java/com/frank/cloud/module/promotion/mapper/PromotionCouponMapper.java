package com.frank.cloud.module.promotion.mapper;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.promotion.entity.PromotionCouponDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionCouponPageReqVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

@Mapper
public interface PromotionCouponMapper extends BaseMapperX<PromotionCouponDO> {

    default int delete(Long id, Collection<Integer> whereStatuses) {
        return update(null, new LambdaUpdateWrapper<PromotionCouponDO>()
                .eq(PromotionCouponDO::getId, id).in(PromotionCouponDO::getStatus, whereStatuses)
                .set(PromotionCouponDO::getIsDeleted, 1));
    }

    default PageResult<PromotionCouponDO> selectPage(PromotionCouponPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PromotionCouponDO>()
                .eqIfPresent(PromotionCouponDO::getTemplateId, reqVO.getTemplateId())
                .eqIfPresent(PromotionCouponDO::getStatus, reqVO.getStatus())
                .inIfPresent(PromotionCouponDO::getUserId, reqVO.getUserIds())
                .betweenIfPresent(PromotionCouponDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(PromotionCouponDO::getId));
    }

    default List<PromotionCouponDO> selectListByTemplateIdAndUserId(Long templateId, Collection<Long> userIds) {
        return selectList(new LambdaQueryWrapperX<PromotionCouponDO>()
                .eq(PromotionCouponDO::getTemplateId, templateId)
                .in(PromotionCouponDO::getUserId, userIds)
        );
    }
}
