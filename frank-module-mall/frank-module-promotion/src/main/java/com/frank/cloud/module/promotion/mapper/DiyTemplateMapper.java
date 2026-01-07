package com.frank.cloud.module.promotion.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.module.promotion.entity.DiyTemplateDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface DiyTemplateMapper extends BaseMapperX<DiyTemplateDO> {

    default DiyTemplateDO selectByName(String name) {
        return selectOne(DiyTemplateDO::getName, name);
    }

    default DiyTemplateDO selectByUsed(boolean used) {
        return selectOne(DiyTemplateDO::getUsed, used);
    }
}
