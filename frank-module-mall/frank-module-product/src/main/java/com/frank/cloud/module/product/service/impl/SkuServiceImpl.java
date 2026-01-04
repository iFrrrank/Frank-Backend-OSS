package com.frank.cloud.module.product.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.module.product.entity.SkuDO;
import com.frank.cloud.module.product.mapper.SkuMapper;
import com.frank.cloud.module.product.service.SkuService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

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

    /**
     * 更新 SKU 属性
     *
     * @param propertyId   属性 Id
     * @param propertyName 属性名
     */
    @SuppressWarnings("checkstyle:AbbreviationAsWordInName")
    @Override
    public int updateSkuProperty(Long propertyId, String propertyName) {
        // 获取所有的 sku
        List<SkuDO> skuDOList = skuMapper.selectList();
        // 处理后需要更新的 sku
        List<SkuDO> updateSkus = new ArrayList<>();
        if (CollUtil.isEmpty(skuDOList)) {
            return 0;
        }
        skuDOList.stream().filter(sku -> sku.getProperties() != null).forEach(sku -> sku.getProperties().forEach(property -> {
            if (property.getPropertyId().equals(propertyId)) {
                property.setPropertyName(propertyName);
                updateSkus.add(sku);
            }
        }));
        if (CollUtil.isEmpty(updateSkus)) {
            return 0;
        }

        skuMapper.updateBatch(updateSkus);
        return updateSkus.size();
    }

    /**
     * 更新 SKU 属性值
     *
     * @param propertyValueId   属性值 Id
     * @param propertyValueName 属性值名
     * @return 影响的行数
     */
    @SuppressWarnings("checkstyle:AbbreviationAsWordInName")
    @Override
    public int updateSkuPropertyValue(Long propertyValueId, String propertyValueName) {
        // 获取所有的 sku
        List<SkuDO> skuDOList = skuMapper.selectList();
        // 处理后需要更新的 sku
        List<SkuDO> updateSkus = new ArrayList<>();
        if (CollUtil.isEmpty(skuDOList)) {
            return 0;
        }
        skuDOList.stream().filter(sku -> sku.getProperties() != null).forEach(sku -> sku.getProperties().forEach(property -> {
            if (property.getValueId().equals(propertyValueId)) {
                property.setValueName(propertyValueName);
                updateSkus.add(sku);
            }
        }));
        if (CollUtil.isEmpty(updateSkus)) {
            return 0;
        }

        skuMapper.updateBatch(updateSkus);
        return updateSkus.size();
    }
}
