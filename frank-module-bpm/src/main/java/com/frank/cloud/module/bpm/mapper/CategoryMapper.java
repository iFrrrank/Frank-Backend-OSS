package com.frank.cloud.module.bpm.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.bpm.entity.CategoryDO;
import com.frank.cloud.module.bpm.entity.vo.CategoryPageReqVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CategoryMapper extends BaseMapperX<CategoryDO> {

    default CategoryDO selectByName(String name) {
        return selectOne(CategoryDO::getName, name);
    }

    default CategoryDO selectByCode(String code) {
        return selectOne(CategoryDO::getCode, code);
    }

    default PageResult<CategoryDO> selectPage(CategoryPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CategoryDO>()
                .likeIfPresent(CategoryDO::getName, reqVO.getName())
                .likeIfPresent(CategoryDO::getCode, reqVO.getCode())
                .eqIfPresent(CategoryDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(CategoryDO::getCreateTime, reqVO.getCreateTime())
                .orderByAsc(CategoryDO::getSort));
    }

    default List<CategoryDO> selectListByStatus(Integer status) {
        return selectList(CategoryDO::getStatus, status);
    }
}
