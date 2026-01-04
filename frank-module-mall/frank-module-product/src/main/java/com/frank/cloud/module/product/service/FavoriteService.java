package com.frank.cloud.module.product.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.product.entity.FavoriteDO;
import com.frank.cloud.module.product.entity.vo.FavoritePageReqVO;

import javax.validation.Valid;

public interface FavoriteService {

    /**
     * 获取商品收藏分页列表
     *
     * @param pageVO 商品收藏分页请求
     * @return 商品收藏分页列表
     */
    PageResult<FavoriteDO> getFavoritePage(@Valid FavoritePageReqVO pageVO);
}
