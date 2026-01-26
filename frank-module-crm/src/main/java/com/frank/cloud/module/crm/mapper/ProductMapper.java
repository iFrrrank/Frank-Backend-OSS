package com.frank.cloud.module.crm.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.MPJLambdaWrapperX;
import com.frank.cloud.module.crm.entity.ProductDO;
import com.frank.cloud.module.crm.entity.vo.ProductPageReqVO;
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

    default PageResult<ProductDO> selectPage(ProductPageReqVO reqVO) {
        return selectPage(reqVO, new MPJLambdaWrapperX<ProductDO>()
                .likeIfPresent(ProductDO::getName, reqVO.getName())
                .eqIfPresent(ProductDO::getStatus, reqVO.getStatus())
                .orderByDesc(ProductDO::getId));
    }
}
