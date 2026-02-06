package com.frank.cloud.module.erp.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.erp.entity.ErpProductDO;
import com.frank.cloud.module.erp.entity.vo.ErpProductPageReqVO;
import com.frank.cloud.module.erp.entity.vo.ErpProductRespVO;
import com.frank.cloud.module.erp.entity.vo.ProductSaveReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

public interface ErpProductService {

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
    ErpProductDO getProduct(Long id);

    /**
     * 获取产品分页列表
     *
     * @param pageReqVO 产品分页请求
     * @return 产品分页列表
     */
    PageResult<ErpProductRespVO> getProductVOPage(@Valid ErpProductPageReqVO pageReqVO);

    /**
     * 获取指定状态的产品列表
     *
     * @param status 产品状态
     * @return 产品列表
     */
    List<ErpProductRespVO> getProductVOListByStatus(Integer status);

    /**
     * 通过产品分类 Id 获取产品数量
     *
     * @param categoryId 产品分类 Id
     * @return 产品数量
     */
    Long getProductCountByCategoryId(Long categoryId);

    /**
     * 通过产品单位 Id 获取产品数量
     *
     * @param unitId 产品单位 Id
     * @return 产品数量
     */
    Long getProductCountByUnitId(Long unitId);

    /**
     * 校验产品列表的有效性
     *
     * @param ids 产品 Ids
     * @return 产品列表
     */
    List<ErpProductDO> validProductList(Collection<Long> ids);

    /**
     * 获取产品 VO Map
     *
     * @param ids 产品 Ids
     * @return 产品 VO Map
     */
    default Map<Long, ErpProductRespVO> getProductVOMap(Collection<Long> ids) {
        return convertMap(getProductVOList(ids), ErpProductRespVO::getId);
    }

    /**
     * 获取产品 VO 列表
     *
     * @param ids 产品 Ids
     * @return 产品 VO 列表
     */
    List<ErpProductRespVO> getProductVOList(Collection<Long> ids);
}
