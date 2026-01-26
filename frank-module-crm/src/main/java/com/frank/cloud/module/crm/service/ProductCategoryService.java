package com.frank.cloud.module.crm.service;

import com.frank.cloud.module.crm.entity.ProductCategoryDO;
import com.frank.cloud.module.crm.entity.vo.ProductCategoryCreateReqVO;
import com.frank.cloud.module.crm.entity.vo.ProductCategoryListReqVO;

import javax.validation.Valid;
import java.util.List;

public interface ProductCategoryService {

    /**
     * 创建产品分类
     *
     * @param createReqVO 创建产品分类请求
     * @return 产品分类 Id
     */
    Long createProductCategory(@Valid ProductCategoryCreateReqVO createReqVO);

    /**
     * 更新产品分类
     *
     * @param updateReqVO 更新产品分类请求
     */
    void updateProductCategory(@Valid ProductCategoryCreateReqVO updateReqVO);

    /**
     * 删除产品分类
     *
     * @param id 产品分类 Id
     */
    void deleteProductCategory(Long id);

    /**
     * 获取产品分类
     *
     * @param id 产品分类 Id
     * @return 产品分类
     */
    ProductCategoryDO getProductCategory(Long id);

    /**
     * 获取产品分类列表
     *
     * @param listReqVO 产品分类列表请求
     * @return 产品分类列表
     */
    List<ProductCategoryDO> getProductCategoryList(@Valid ProductCategoryListReqVO listReqVO);
}
