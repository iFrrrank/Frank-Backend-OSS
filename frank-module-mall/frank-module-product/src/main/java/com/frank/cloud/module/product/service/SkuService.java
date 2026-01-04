package com.frank.cloud.module.product.service;

import com.frank.cloud.module.product.entity.SkuDO;

public interface SkuService {

    /**
     * 获取商品 SKU 详情
     *
     * @param id             SKU Id
     * @param includeDeleted 是否包含已删除的
     * @return 商品 SKU 详情
     */
    SkuDO getSku(Long id, boolean includeDeleted);

    /**
     * 获取商品 SKU 详情
     *
     * @param id SKU Id
     * @return 商品 SKU 详情
     */
    SkuDO getSku(Long id);

    /**
     * 更新 SKU 属性
     *
     * @param propertyId   属性 Id
     * @param propertyName 属性名
     * @return 影响的行数
     */
    int updateSkuProperty(Long propertyId, String propertyName);

    /**
     * 更新 SKU 属性值
     *
     * @param propertyValueId   属性值 Id
     * @param propertyValueName 属性值名
     * @return 影响的行数
     */
    int updateSkuPropertyValue(Long propertyValueId, String propertyValueName);
}
