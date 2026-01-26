package com.frank.cloud.module.crm.service;

import com.frank.cloud.module.crm.entity.ProductCategoryDO;
import com.frank.cloud.module.crm.entity.vo.ProductCategoryCreateReqVO;

import javax.validation.Valid;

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
}
