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
     * 获取商品 SPU 详情
     *
     * @param id             SPU Id
     * @param includeDeleted 是否包含已删除的
     * @return 商品 SPU 详情
     */
    @Override
    public SpuDO getSpu(Long id, boolean includeDeleted) {
        if (includeDeleted) {
            return spuMapper.selectByIdIncludeDeleted(id);
        }
        return getSpu(id);
    }

    /**
     * 获取商品 SPU 详情
     *
     * @param id SPU Id
     * @return 商品 SPU 详情
     */
    @Override
    public SpuDO getSpu(Long id) {
        return spuMapper.selectById(id);
    }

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
