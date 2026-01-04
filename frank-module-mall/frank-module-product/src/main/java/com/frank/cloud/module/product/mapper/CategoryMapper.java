package com.frank.cloud.module.product.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.product.entity.CategoryDO;
import com.frank.cloud.module.product.entity.vo.CategoryListReqVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CategoryMapper extends BaseMapperX<CategoryDO> {

    default List<CategoryDO> selectList(CategoryListReqVO listReqVO) {
        return selectList(new LambdaQueryWrapperX<CategoryDO>()
                .likeIfPresent(CategoryDO::getName, listReqVO.getName())
                .eqIfPresent(CategoryDO::getParentId, listReqVO.getParentId())
                .inIfPresent(CategoryDO::getId, listReqVO.getParentIds())
                .eqIfPresent(CategoryDO::getStatus, listReqVO.getStatus())
                .orderByDesc(CategoryDO::getId));
    }

    default Long selectCountByParentId(Long parentId) {
        return selectCount(CategoryDO::getParentId, parentId);
    }
}
