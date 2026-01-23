package com.frank.cloud.module.crm.service;

import com.frank.cloud.module.crm.entity.ProductDO;

import java.util.Collection;
import java.util.List;

public interface ProductService {

    /**
     * 校验产品的有效性
     *
     * @param ids 产品 Ids
     * @return 产品列表
     */
    List<ProductDO> validProductList(Collection<Long> ids);
}
