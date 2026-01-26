package com.frank.cloud.module.crm.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.module.crm.entity.ProductDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ProductMapper extends BaseMapperX<ProductDO> {

    default Long selectCountByCategoryId(Long categoryId) {
        return selectCount(ProductDO::getCategoryId, categoryId);
    }

    default ProductDO selectByNo(String no) {
        return selectOne(ProductDO::getNo, no);
    }

    default List<ProductDO> selectListByStatus(Integer status) {
        return selectList(ProductDO::getStatus, status);
    }
}
