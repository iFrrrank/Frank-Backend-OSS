package com.frank.cloud.module.product.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.util.collection.CollectionUtils;
import com.frank.cloud.module.product.entity.SpuDO;
import com.frank.cloud.module.product.mapper.SpuMapper;
import com.frank.cloud.module.product.service.SpuService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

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

    /**
     * 获取商品 SPU 列表
     *
     * @param ids SPU Ids
     * @return 商品 SPU 列表
     */
    @Override
    public List<SpuDO> getSpuList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        Map<Long, SpuDO> spuMap = convertMap(spuMapper.selectByIds(ids), SpuDO::getId);
        return convertList(ids, spuMap::get);
    }

    /**
     * 获取商品 SPU Map
     *
     * @param ids SPU Ids
     * @return 商品 SPU Map
     */
    @Override
    public Map<Long, SpuDO> getSpuMap(Collection<Long> ids) {
        List<SpuDO> list = getSpuList(ids);
        return CollectionUtils.convertMap(list, SpuDO::getId);
    }
}
