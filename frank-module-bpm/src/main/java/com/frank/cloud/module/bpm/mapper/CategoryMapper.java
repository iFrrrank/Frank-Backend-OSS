package com.frank.cloud.module.bpm.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.module.bpm.entity.CategoryDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface CategoryMapper extends BaseMapperX<CategoryDO> {

    default CategoryDO selectByName(String name) {
        return selectOne(CategoryDO::getName, name);
    }

    default CategoryDO selectByCode(String code) {
        return selectOne(CategoryDO::getCode, code);
    }
}
