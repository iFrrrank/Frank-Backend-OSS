package com.frank.cloud.module.crm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.crm.entity.ProductDO;
import com.frank.cloud.module.crm.entity.vo.ProductPageReqVO;
import com.frank.cloud.module.crm.entity.vo.ProductSaveReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

public interface ProductService {

    /**
     * 创建产品
     *
     * @param createReqVO 创建产品请求
     * @return 产品 Id
     */
    Long createProduct(@Valid ProductSaveReqVO createReqVO);

    /**
     * 更新产品
     *
     * @param updateReqVO 更新产品请求
     */
    void updateProduct(@Valid ProductSaveReqVO updateReqVO);

    /**
     * 删除产品
     *
     * @param id 产品 Id
     */
    void deleteProduct(Long id);

    /**
     * 获取产品
     *
     * @param id 产品 Id
     * @return 产品
     */
    ProductDO getProduct(Long id);

    /**
     * 获取指定状态的产品列表
     *
     * @param status 产品状态
     * @return 产品列表
     */
    List<ProductDO> getProductListByStatus(Integer status);

    /**
     * 获取产品分页列表
     *
     * @param pageVO 产品分页请求
     * @return 产品分页列表
     */
    PageResult<ProductDO> getProductPage(@Valid ProductPageReqVO pageVO);

    /**
     * 校验产品的有效性
     *
     * @param ids 产品 Ids
     * @return 产品列表
     */
    List<ProductDO> validProductList(Collection<Long> ids);

    /**
     * 获取产品 Map
     *
     * @param ids 产品 Ids
     * @return 产品 Map
     */
    default Map<Long, ProductDO> getProductMap(Collection<Long> ids) {
        return convertMap(getProductList(ids), ProductDO::getId);
    }

    /**
     * 获取产品列表
     *
     * @param ids 产品 Ids
     * @return 产品列表
     */
    List<ProductDO> getProductList(Collection<Long> ids);

    /**
     * 获取产品数量
     *
     * @param categoryId 产品分类 Id
     * @return 产品数量
     */
    Long getProductByCategoryId(Long categoryId);
}
