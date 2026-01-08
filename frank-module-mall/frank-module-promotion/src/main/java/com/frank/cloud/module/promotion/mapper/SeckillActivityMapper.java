package com.frank.cloud.module.promotion.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.module.promotion.entity.SeckillActivityDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SeckillActivityMapper extends BaseMapperX<SeckillActivityDO> {

    default List<SeckillActivityDO> selectListBySpuIdAndStatus(Long spuId, Integer status) {
        return selectList(SeckillActivityDO::getSpuId, spuId, SeckillActivityDO::getStatus, status);
    }
}
