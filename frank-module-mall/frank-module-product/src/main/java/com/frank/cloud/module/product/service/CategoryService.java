package com.frank.cloud.module.product.service;

import com.frank.cloud.module.product.entity.CategoryDO;
import com.frank.cloud.module.product.entity.vo.CategoryListReqVO;
import com.frank.cloud.module.product.entity.vo.CategorySaveReqVO;

import javax.validation.Valid;
import java.util.List;

public interface CategoryService {

    /**
     * 创建商品分类
     *
     * @param createReqVO 创建商品分类请求
     * @return 商品分类 Id
     */
    Long createCategory(@Valid CategorySaveReqVO createReqVO);

    /**
     * 更新商品分类
     *
     * @param updateReqVO 更新商品分类请求
     */
    void updateCategory(@Valid CategorySaveReqVO updateReqVO);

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
    CategoryDO getCategory(Long id);

    /**
     * 获取商品分类列表
     *
     * @param listReqVO 商品分类列表请求
     * @return 商品分类列表
     */
    List<CategoryDO> getCategoryList(@Valid CategoryListReqVO listReqVO);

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
}
