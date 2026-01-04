package com.frank.cloud.module.product.service;

public interface SpuService {

    /**
     * 通过商品分类 Id 查询 SPU 数量
     *
     * @param categoryId 商品分类 Id
     * @return SPU 数量
     */
    Long getSpuCountByCategoryId(Long categoryId);
}
