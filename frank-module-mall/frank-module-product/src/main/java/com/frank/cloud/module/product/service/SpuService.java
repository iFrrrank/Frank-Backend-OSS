package com.frank.cloud.module.product.service;

import com.frank.cloud.module.product.entity.SpuDO;

public interface SpuService {

    /**
     * 获取商品 SPU 详情
     *
     * @param id             SPU Id
     * @param includeDeleted 是否包含已删除的
     * @return 商品 SPU 详情
     */
    SpuDO getSpu(Long id, boolean includeDeleted);

    /**
     * 获取商品 SPU 详情
     *
     * @param id SPU Id
     * @return 商品 SPU 详情
     */
    SpuDO getSpu(Long id);

    /**
     * 通过商品分类 Id 查询 SPU 数量
     *
     * @param categoryId 商品分类 Id
     * @return SPU 数量
     */
    Long getSpuCountByCategoryId(Long categoryId);
}
