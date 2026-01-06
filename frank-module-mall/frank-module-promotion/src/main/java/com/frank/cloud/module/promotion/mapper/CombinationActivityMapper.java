package com.frank.cloud.module.promotion.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.module.promotion.entity.CombinationActivityDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CombinationActivityMapper extends BaseMapperX<CombinationActivityDO> {

    default List<CombinationActivityDO> selectListByStatus(Integer status) {
        return selectList(CombinationActivityDO::getStatus, status);
    }
}
