package com.frank.cloud.module.product.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.product.entity.FavoriteDO;
import com.frank.cloud.module.product.entity.vo.FavoritePageReqVO;
import com.frank.cloud.module.product.mapper.FavoriteMapper;
import com.frank.cloud.module.product.service.FavoriteService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class FavoriteServiceImpl implements FavoriteService {

    @Resource
    private FavoriteMapper favoriteMapper;

    /**
     * 获取商品收藏分页列表
     *
     * @param pageVO 商品收藏分页请求
     * @return 商品收藏分页列表
     */
    @Override
    public PageResult<FavoriteDO> getFavoritePage(FavoritePageReqVO pageVO) {
        return favoriteMapper.selectPageByUserId(pageVO);
    }
}
