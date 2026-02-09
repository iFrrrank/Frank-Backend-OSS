package com.frank.cloud.module.product.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.product.entity.ProductBrandDO;
import com.frank.cloud.module.product.entity.vo.ProductBrandCreateReqVO;
import com.frank.cloud.module.product.entity.vo.ProductBrandListReqVO;
import com.frank.cloud.module.product.entity.vo.ProductBrandPageReqVO;
import com.frank.cloud.module.product.entity.vo.ProductBrandUpdateReqVO;

import javax.validation.Valid;
import java.util.List;

public interface ProductBrandService {

    /**
     * 创建品牌
     *
     * @param createReqVO 创建品牌请求
     * @return 品牌 Id
     */
    Long createBrand(@Valid ProductBrandCreateReqVO createReqVO);

    /**
     * 更新品牌
     *
     * @param updateReqVO 更新品牌请求
     */
    void updateBrand(@Valid ProductBrandUpdateReqVO updateReqVO);

    /**
     * 删除品牌
     *
     * @param id 品牌 Id
     */
    void deleteBrand(Long id);

    /**
     * 获取品牌
     *
     * @param id 品牌 Id
     * @return 品牌
     */
    ProductBrandDO getBrand(Long id);

    /**
     * 获取品牌精简信息列表
     *
     * @param status 品牌状态
     * @return 品牌精简信息列表
     */
    List<ProductBrandDO> getSimpleBrandList(Integer status);

    /**
     * 获取品牌分页列表
     *
     * @param pageVO 品牌分页请求
     * @return 品牌分页列表
     */
    PageResult<ProductBrandDO> getBrandPage(@Valid ProductBrandPageReqVO pageVO);

    /**
     * 获取品牌列表
     *
     * @param listVO 品牌列表请求
     * @return 品牌列表
     */
    List<ProductBrandDO> getBrandList(@Valid ProductBrandListReqVO listVO);

    /**
     * 校验商品品牌是否合法
     *
     * @param id 品牌 Id
     */
    void validateProductBrand(Long id);
}
