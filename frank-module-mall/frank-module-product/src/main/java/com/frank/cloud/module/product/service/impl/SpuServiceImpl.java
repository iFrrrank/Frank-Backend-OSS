package com.frank.cloud.module.product.service.impl;

import com.frank.cloud.module.product.entity.SpuDO;
import com.frank.cloud.module.product.mapper.SpuMapper;
import com.frank.cloud.module.product.service.SpuService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class SpuServiceImpl implements SpuService {

    @Resource
    private SpuMapper spuMapper;

    /**
     * 通过商品分类 Id 查询 SPU 数量
     *
     * @param categoryId 商品分类 Id
     * @return SPU 数量
     */
    @Override
    public Long getSpuCountByCategoryId(Long categoryId) {
        return spuMapper.selectCount(SpuDO::getCategoryId, categoryId);
    }
}
