package com.frank.cloud.module.crm.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.crm.entity.ProductCategoryDO;
import com.frank.cloud.module.crm.entity.vo.ProductCategoryListReqVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ProductCategoryMapper extends BaseMapperX<ProductCategoryDO> {

    default ProductCategoryDO selectByParentIdAndName(Long parentId, String name) {
        return selectOne(ProductCategoryDO::getParentId, parentId, ProductCategoryDO::getName, name);
    }

    default Long selectCountByParentId(Long parentId) {
        return selectCount(ProductCategoryDO::getParentId, parentId);
    }

    default List<ProductCategoryDO> selectList(ProductCategoryListReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<ProductCategoryDO>()
                .likeIfPresent(ProductCategoryDO::getName, reqVO.getName())
                .eqIfPresent(ProductCategoryDO::getParentId, reqVO.getParentId())
                .orderByDesc(ProductCategoryDO::getId));
    }
}
