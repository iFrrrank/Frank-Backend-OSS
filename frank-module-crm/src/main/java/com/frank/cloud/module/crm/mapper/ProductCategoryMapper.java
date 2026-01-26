package com.frank.cloud.module.crm.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.module.crm.entity.ProductCategoryDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ProductCategoryMapper extends BaseMapperX<ProductCategoryDO> {

    default ProductCategoryDO selectByParentIdAndName(Long parentId, String name) {
        return selectOne(ProductCategoryDO::getParentId, parentId, ProductCategoryDO::getName, name);
    }

    default Long selectCountByParentId(Long parentId) {
        return selectCount(ProductCategoryDO::getParentId, parentId);
    }
}
