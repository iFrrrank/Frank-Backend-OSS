package com.frank.cloud.module.promotion.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.promotion.entity.DiyPageDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface DiyPageMapper extends BaseMapperX<DiyPageDO> {

    default DiyPageDO selectByNameAndTemplateIdIsNull(String name) {
        return selectOne(new LambdaQueryWrapperX<DiyPageDO>().eq(DiyPageDO::getName, name).isNull(DiyPageDO::getTemplateId));
    }
}
