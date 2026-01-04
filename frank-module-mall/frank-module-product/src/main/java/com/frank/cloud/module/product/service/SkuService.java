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
}
