package com.frank.cloud.module.product.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.product.entity.ProductBrowseHistoryDO;
import com.frank.cloud.module.product.entity.ProductBrowseHistoryPageReqVO;

import javax.validation.Valid;

public interface ProductBrowseHistoryService {

    /**
     * 获取商品浏览记录分页列表
     *
     * @param pageReqVO 商品浏览记录分页请求
     * @return 商品浏览记录分页列表
     */
    PageResult<ProductBrowseHistoryDO> getBrowseHistoryPage(@Valid ProductBrowseHistoryPageReqVO pageReqVO);
}
