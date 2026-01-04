package com.frank.cloud.module.product.service.impl;

import com.frank.cloud.module.product.entity.SkuDO;
import com.frank.cloud.module.product.mapper.SkuMapper;
import com.frank.cloud.module.product.service.SkuService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class SkuServiceImpl implements SkuService {

    @Resource
    private SkuMapper skuMapper;

    /**
     * 获取商品 SKU 详情
     *
     * @param id             SKU Id
     * @param includeDeleted 是否包含已删除的
     * @return 商品 SKU 详情
     */
    @Override
    public SkuDO getSku(Long id, boolean includeDeleted) {
        if (includeDeleted) {
            return skuMapper.selectByIdIncludeDeleted(id);
        }
        return getSku(id);
    }

    /**
     * 获取商品 SKU 详情
     *
     * @param id SKU Id
     * @return 商品 SKU 详情
     */
    @Override
    public SkuDO getSku(Long id) {
        return skuMapper.selectById(id);
    }
}
