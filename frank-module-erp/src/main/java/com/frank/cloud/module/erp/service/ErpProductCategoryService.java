package com.frank.cloud.module.erp.service;

import com.frank.cloud.module.erp.entity.ErpProductCategoryDO;
import com.frank.cloud.module.erp.entity.vo.ErpProductCategoryListReqVO;
import com.frank.cloud.module.erp.entity.vo.ErpProductCategorySaveReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

public interface ErpProductCategoryService {

    /**
     * 创建产品分类
     *
     * @param createReqVO 创建产品分类请求
     * @return 产品分类 Id
     */
    Long createProductCategory(@Valid ErpProductCategorySaveReqVO createReqVO);

    /**
     * 更新产品分类
     *
     * @param updateReqVO 更新产品分类请求
     */
    void updateProductCategory(@Valid ErpProductCategorySaveReqVO updateReqVO);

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
    ErpProductCategoryDO getProductCategory(Long id);

    /**
     * 获取产品分类列表
     *
     * @param listReqVO 产品分类列表请求
     * @return 产品分类列表
     */
    List<ErpProductCategoryDO> getProductCategoryList(@Valid ErpProductCategoryListReqVO listReqVO);

    /**
     * 获取产品分类列表
     *
     * @param ids 产品分类 Ids
     * @return 产品分类列表
     */
    List<ErpProductCategoryDO> getProductCategoryList(Collection<Long> ids);

    /**
     * 获取产品分类 Map
     *
     * @param ids 产品分类 Ids
     * @return 产品分类 Map
     */
    default Map<Long, ErpProductCategoryDO> getProductCategoryMap(Collection<Long> ids) {
        return convertMap(getProductCategoryList(ids), ErpProductCategoryDO::getId);
    }
}
