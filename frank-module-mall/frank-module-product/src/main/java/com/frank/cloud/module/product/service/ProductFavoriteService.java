package com.frank.cloud.module.product.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.product.entity.ProductFavoriteDO;
import com.frank.cloud.module.product.entity.vo.ProductFavoritePageReqVO;

import javax.validation.Valid;

public interface ProductFavoriteService {

    /**
     * 获取商品收藏分页列表
     *
     * @param pageVO 商品收藏分页请求
     * @return 商品收藏分页列表
     */
    PageResult<ProductFavoriteDO> getFavoritePage(@Valid ProductFavoritePageReqVO pageVO);
}
