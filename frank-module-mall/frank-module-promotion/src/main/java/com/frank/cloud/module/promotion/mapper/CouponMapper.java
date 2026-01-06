package com.frank.cloud.module.promotion.mapper;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.module.promotion.entity.CouponDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;

@Mapper
public interface CouponMapper extends BaseMapperX<CouponDO> {

    default int delete(Long id, Collection<Integer> whereStatuses) {
        return update(null, new LambdaUpdateWrapper<CouponDO>()
                .eq(CouponDO::getId, id).in(CouponDO::getStatus, whereStatuses)
                .set(CouponDO::getIsDeleted, 1));
    }
}
