package com.frank.cloud.module.promotion.service;

import com.frank.cloud.module.api.ProductSkuApi;
import com.frank.cloud.module.api.ProductSpuApi;
import com.frank.cloud.module.api.dto.ProductSkuRespDTO;
import com.frank.cloud.module.api.dto.ProductSpuRespDTO;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SKU_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SPU_NOT_EXISTS;
import static java.util.Collections.singletonList;

public abstract class AbstractPromotionActivityService {

    @Resource
    protected ProductSpuApi productSpuApi;

    @Resource
    protected ProductSkuApi productSkuApi;

    /**
     * 校验活动商品是否都存在
     *
     * @param spuId    商品 SPU Id
     * @param products 商品列表
     */
    protected <T> void validateProductExistsBase(Long spuId, List<T> products, Function<T, Long> skuIdExtractor) {
        // 1. 校验商品 SPU 是否存在
        ProductSpuRespDTO spu = productSpuApi.getSpu(spuId).getCheckedData();
        if (spu == null) {
            throw exception(SPU_NOT_EXISTS);
        }

        // 2. 校验商品 SKU 都存在
        List<ProductSkuRespDTO> skus = productSkuApi.getSkuListBySpuId(singletonList(spuId)).getCheckedData();
        Map<Long, ProductSkuRespDTO> skuMap = convertMap(skus, ProductSkuRespDTO::getId);

        // 3. 遍历校验，使用传入的提取器获取 skuId
        products.forEach(product -> {
            Long skuId = skuIdExtractor.apply(product);
            if (!skuMap.containsKey(skuId)) {
                throw exception(SKU_NOT_EXISTS);
            }
        });
    }
}
