package com.frank.cloud.module.product.service;

import com.frank.cloud.module.product.entity.ProductCategoryDO;
import com.frank.cloud.module.product.entity.vo.ProductCategoryListReqVO;
import com.frank.cloud.module.product.entity.vo.ProductCategorySaveReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;

public interface ProductCategoryService {

    /**
     * 创建商品分类
     *
     * @param createReqVO 创建商品分类请求
     * @return 商品分类 Id
     */
    Long createCategory(@Valid ProductCategorySaveReqVO createReqVO);

    /**
     * 更新商品分类
     *
     * @param updateReqVO 更新商品分类请求
     */
    void updateCategory(@Valid ProductCategorySaveReqVO updateReqVO);

    /**
     * 删除商品分类
     *
     * @param id 商品分类 Id
     */
    void deleteCategory(Long id);

    /**
     * 获取商品分类
     *
     * @param id 商品分类 Id
     * @return 商品分类
     */
    ProductCategoryDO getCategory(Long id);

    /**
     * 获取商品分类列表
     *
     * @param listReqVO 商品分类列表请求
     * @return 商品分类列表
     */
    List<ProductCategoryDO> getCategoryList(@Valid ProductCategoryListReqVO listReqVO);

    /**
     * 校验商品分类
     *
     * @param id 商品分类 Id
     */
    void validateCategory(Long id);

    /**
     * 获取商品分类层级
     *
     * @param id 商品分类 Id
     * @return 商品分类层级
     */
    Integer getCategoryLevel(Long id);

    /**
     * 校验商品分类是否有效。如下情况，视为无效：
     * 1. 商品分类 Id 不存在
     * 2. 商品分类被禁用
     * 3. 商品分类层级校验，必须使用第二级的商品分类及以下
     *
     * @param ids 商品分类 Ids
     */
    void validateCategoryList(Collection<Long> ids);
}
