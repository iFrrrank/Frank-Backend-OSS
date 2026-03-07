package com.frank.cloud.module.product.service;

import com.frank.cloud.module.api.dto.ProductSkuUpdateStockReqDTO;
import com.frank.cloud.module.product.entity.ProductSkuDO;
import com.frank.cloud.module.product.entity.vo.ProductSkuSaveReqVO;

import java.util.Collection;
import java.util.List;

public interface ProductSkuService {

    /**
     * 获取商品 SKU 详情
     *
     * @param id             SKU Id
     * @param includeDeleted 是否包含已删除的
     * @return 商品 SKU 详情
     */
    ProductSkuDO getSku(Long id, boolean includeDeleted);

    /**
     * 获取商品 SKU 详情
     *
     * @param id SKU Id
     * @return 商品 SKU 详情
     */
    ProductSkuDO getSku(Long id);

    /**
     * 更新 SKU 属性
     *
     * @param propertyId   属性 Id
     * @param propertyName 属性名
     */
    void updateSkuProperty(Long propertyId, String propertyName);

    /**
     * 更新 SKU 属性值
     *
     * @param propertyValueId   属性值 Id
     * @param propertyValueName 属性值名
     */
    void updateSkuPropertyValue(Long propertyValueId, String propertyValueName);

    /**
     * 对 SKU 的组合的属性进行合法性校验
     *
     * @param skuList  SKU 组合的集合
     * @param specType 是否是默认属性
     */
    void validateSkuList(List<ProductSkuSaveReqVO> skuList, Boolean specType);

    /**
     * 批量创建 SKU
     *
     * @param spuId 商品 SPU Id
     * @param list  SKU 集合
     */
    void createSkuList(Long spuId, List<ProductSkuSaveReqVO> list);

    /**
     * 批量更新 SKU
     *
     * @param spuId 商品 SPU Id
     * @param list  SKU 集合
     */
    void updateSkuList(Long spuId, List<ProductSkuSaveReqVO> list);

    /**
     * 通过 SPU Id 删除 SKU
     *
     * @param spuId 商品 SPU Id
     */
    void deleteSkuBySpuId(Long spuId);

    /**
     * 获取商品 SKU 列表
     *
     * @param id 商品 SKU Id
     * @return 商品 SKU 列表
     */
    List<ProductSkuDO> getSkuListBySpuId(Long id);

    /**
     * 获得 SPU 对应的 SKU 集合
     *
     * @param spuIds 商品 SPU Ids
     * @return 商品 SKU 集合
     */
    List<ProductSkuDO> getSkuListBySpuId(Collection<Long> spuIds);

    /**
     * 获取商品 SKU 列表
     *
     * @param ids 商品 SKU Ids
     * @return 商品 SKU 列表
     */
    List<ProductSkuDO> getSkuList(Collection<Long> ids);

    /**
     * 更新 SKU 库存（增量）
     * 如果更新的库存不足，会抛出异常
     *
     * @param updateStockReqDTO 更新 SKU 库存请求
     */
    void updateSkuStock(ProductSkuUpdateStockReqDTO updateStockReqDTO);
}
