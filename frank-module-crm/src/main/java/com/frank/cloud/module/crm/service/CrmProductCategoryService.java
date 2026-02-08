package com.frank.cloud.module.crm.service;

import com.frank.cloud.module.crm.entity.CrmProductCategoryDO;
import com.frank.cloud.module.crm.entity.vo.CrmProductCategoryCreateReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmProductCategoryListReqVO;

import javax.validation.Valid;
import java.util.List;

public interface CrmProductCategoryService {

    /**
     * 创建产品分类
     *
     * @param createReqVO 创建产品分类请求
     * @return 产品分类 Id
     */
    Long createProductCategory(@Valid CrmProductCategoryCreateReqVO createReqVO);

    /**
     * 更新产品分类
     *
     * @param updateReqVO 更新产品分类请求
     */
    void updateProductCategory(@Valid CrmProductCategoryCreateReqVO updateReqVO);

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
    CrmProductCategoryDO getProductCategory(Long id);

    /**
     * 获取产品分类列表
     *
     * @param listReqVO 产品分类列表请求
     * @return 产品分类列表
     */
    List<CrmProductCategoryDO> getProductCategoryList(@Valid CrmProductCategoryListReqVO listReqVO);
}
