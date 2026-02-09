package com.frank.cloud.module.product.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.product.entity.ProductFavoriteDO;
import com.frank.cloud.module.product.entity.vo.ProductFavoritePageReqVO;
import com.frank.cloud.module.product.mapper.ProductFavoriteMapper;
import com.frank.cloud.module.product.service.ProductFavoriteService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class ProductFavoriteServiceImpl implements ProductFavoriteService {

    @Resource
    private ProductFavoriteMapper favoriteMapper;

    /**
     * 获取商品收藏分页列表
     *
     * @param pageVO 商品收藏分页请求
     * @return 商品收藏分页列表
     */
    @Override
    public PageResult<ProductFavoriteDO> getFavoritePage(ProductFavoritePageReqVO pageVO) {
        return favoriteMapper.selectPageByUserId(pageVO);
    }
}
