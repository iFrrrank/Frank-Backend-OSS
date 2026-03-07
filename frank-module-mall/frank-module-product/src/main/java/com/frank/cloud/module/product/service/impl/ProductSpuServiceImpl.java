package com.frank.cloud.module.product.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.collection.CollectionUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.enums.ProductSpuStatusEnum;
import com.frank.cloud.module.enums.SpuStatusEnum;
import com.frank.cloud.module.product.entity.ProductSpuDO;
import com.frank.cloud.module.product.entity.vo.ProductSkuSaveReqVO;
import com.frank.cloud.module.product.entity.vo.ProductSpuPageReqVO;
import com.frank.cloud.module.product.entity.vo.ProductSpuSaveReqVO;
import com.frank.cloud.module.product.entity.vo.ProductSpuUpdateStatusReqVO;
import com.frank.cloud.module.product.mapper.ProductSpuMapper;
import com.frank.cloud.module.product.service.ProductBrandService;
import com.frank.cloud.module.product.service.ProductCategoryService;
import com.frank.cloud.module.product.service.ProductSkuService;
import com.frank.cloud.module.product.service.ProductSpuService;
import com.google.common.collect.Maps;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.getMinValue;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.getSumValue;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SPU_NOT_ENABLE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SPU_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SPU_NOT_RECYCLE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SPU_SAVE_FAIL_CATEGORY_LEVEL_ERROR;
import static com.frank.cloud.module.product.entity.ProductCategoryDO.CATEGORY_LEVEL;

@Service
public class ProductSpuServiceImpl implements ProductSpuService {

    @Resource
    private ProductSpuMapper spuMapper;

    @Resource
    private ProductBrandService brandService;

    @Resource
    private ProductCategoryService categoryService;

    @Resource
    @Lazy
    private ProductSkuService skuService;

    /**
     * 创建商品 SPU
     *
     * @param createReqVO 创建商品 SPU 请求
     * @return SPU Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createSpu(ProductSpuSaveReqVO createReqVO) {
        // 校验分类、品牌
        validateCategory(createReqVO.getCategoryId());
        brandService.validateProductBrand(createReqVO.getBrandId());
        // 校验 SKU
        List<ProductSkuSaveReqVO> skuSaveReqList = createReqVO.getSkus();
        skuService.validateSkuList(skuSaveReqList, createReqVO.getSpecType());

        ProductSpuDO spu = BeanUtils.toBean(createReqVO, ProductSpuDO.class);
        // 初始化 SPU 中 SKU 相关属性
        initSpuFromSkus(spu, skuSaveReqList);
        // 插入 SPU
        spuMapper.insert(spu);
        // 插入 SKU
        skuService.createSkuList(spu.getId(), skuSaveReqList);
        // 返回
        return spu.getId();
    }

    /**
     * 更新商品 SPU
     *
     * @param updateReqVO 更新商品 SPU 请求
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateSpu(ProductSpuSaveReqVO updateReqVO) {
        // 校验 SPU 是否存在
        ProductSpuDO spu = validateSpuExists(updateReqVO.getId());
        // 校验分类、品牌
        validateCategory(updateReqVO.getCategoryId());
        brandService.validateProductBrand(updateReqVO.getBrandId());
        // 校验 SKU
        List<ProductSkuSaveReqVO> skuSaveReqList = updateReqVO.getSkus();
        skuService.validateSkuList(skuSaveReqList, updateReqVO.getSpecType());

        // 更新 SPU
        ProductSpuDO updateObj = BeanUtils.toBean(updateReqVO, ProductSpuDO.class).setStatus(spu.getStatus());
        initSpuFromSkus(updateObj, skuSaveReqList);
        spuMapper.updateById(updateObj);
        // 批量更新 SKU
        skuService.updateSkuList(updateObj.getId(), updateReqVO.getSkus());
    }

    /**
     * 更新商品 SPU Status
     *
     * @param updateReqVO 更新商品 SPU Status 请求
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateSpuStatus(ProductSpuUpdateStatusReqVO updateReqVO) {
        // 校验存在
        validateSpuExists(updateReqVO.getId());
        // 更新状态
        ProductSpuDO productSpuDO = spuMapper.selectById(updateReqVO.getId()).setStatus(updateReqVO.getStatus());
        spuMapper.updateById(productSpuDO);
    }

    /**
     * 删除商品 SPU
     *
     * @param id 商品 SPU Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteSpu(Long id) {
        // 校验存在
        validateSpuExists(id);
        // 校验商品状态不是回收站不能删除
        ProductSpuDO spuDO = spuMapper.selectById(id);
        // 判断 SPU 状态是否为回收站
        if (ObjectUtil.notEqual(spuDO.getStatus(), SpuStatusEnum.RECYCLE.getStatus())) {
            throw exception(SPU_NOT_RECYCLE);
        }

        // 删除 SPU
        spuMapper.deleteById(id);
        // 删除关联的 SKU
        skuService.deleteSkuBySpuId(id);
    }

    /**
     * 获取商品 SPU 详情
     *
     * @param id             SPU Id
     * @param includeDeleted 是否包含已删除的
     * @return 商品 SPU 详情
     */
    @Override
    public ProductSpuDO getSpu(Long id, boolean includeDeleted) {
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
    public ProductSpuDO getSpu(Long id) {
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
        return spuMapper.selectCount(ProductSpuDO::getCategoryId, categoryId);
    }

    /**
     * 获取商品 SPU 列表
     *
     * @param ids SPU Ids
     * @return 商品 SPU 列表
     */
    @Override
    public List<ProductSpuDO> getSpuList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        Map<Long, ProductSpuDO> spuMap = convertMap(spuMapper.selectByIds(ids), ProductSpuDO::getId);
        return convertList(ids, spuMap::get);
    }

    /**
     * 获取商品 SPU Map
     *
     * @param ids SPU Ids
     * @return 商品 SPU Map
     */
    @Override
    public Map<Long, ProductSpuDO> getSpuMap(Collection<Long> ids) {
        List<ProductSpuDO> list = getSpuList(ids);
        return CollectionUtils.convertMap(list, ProductSpuDO::getId);
    }

    /**
     * 获取指定状态的商品 SPU 列表
     *
     * @param status 商品状态
     * @return 商品 SPU 列表
     */
    @Override
    public List<ProductSpuDO> getSpuListByStatus(Integer status) {
        return spuMapper.selectList(ProductSpuDO::getStatus, status);
    }

    /**
     * 获取商品 SPU 分页列表
     *
     * @param pageVO 商品 SPU 分页请求
     * @return 商品 SPU 分页列表
     */
    @Override
    public PageResult<ProductSpuDO> getSpuPage(ProductSpuPageReqVO pageVO) {
        return spuMapper.selectPage(pageVO);
    }

    /**
     * 获取 SPU 列表标签对应的 Count 数量
     *
     * @return SPU 列表标签对应的 Count 数量
     */
    @Override
    public Map<Integer, Long> getTabsCount() {
        Map<Integer, Long> counts = Maps.newLinkedHashMapWithExpectedSize(5);
        // 查询销售中的商品数量
        counts.put(ProductSpuPageReqVO.FOR_SALE, spuMapper.selectCount(ProductSpuDO::getStatus, SpuStatusEnum.ENABLE.getStatus()));
        // 查询仓库中的商品数量
        counts.put(ProductSpuPageReqVO.IN_WAREHOUSE, spuMapper.selectCount(ProductSpuDO::getStatus, SpuStatusEnum.DISABLE.getStatus()));
        // 查询售空的商品数量
        counts.put(ProductSpuPageReqVO.SOLD_OUT, spuMapper.selectCount(ProductSpuDO::getStock, 0));
        // 查询触发警戒库存的商品数量
        counts.put(ProductSpuPageReqVO.ALERT_STOCK, spuMapper.selectCount());
        // 查询回收站中的商品数量
        counts.put(ProductSpuPageReqVO.RECYCLE_BIN, spuMapper.selectCount(ProductSpuDO::getStatus, SpuStatusEnum.RECYCLE.getStatus()));
        return counts;
    }

    /**
     * 更新商品 SPU 库存（增量）
     *
     * @param stockIncrCounts SPU Id 与库存变化（增量）的 Map 关系
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateSpuStock(Map<Long, Integer> stockIncrCounts) {
        stockIncrCounts.forEach((id, incCount) -> spuMapper.updateStock(id, incCount));
    }

    /**
     * 校验商品是否有效。如下情况，视为无效：
     * 1. 商品 Id 不存在
     * 2. 商品被禁用
     *
     * @param ids 商品 Ids
     * @return 商品 SPU 列表
     */
    @Override
    public List<ProductSpuDO> validateSpuList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        // 获取商品信息
        List<ProductSpuDO> list = spuMapper.selectByIds(ids);
        Map<Long, ProductSpuDO> spuMap = CollectionUtils.convertMap(list, ProductSpuDO::getId);
        // 校验
        ids.forEach(id -> {
            ProductSpuDO spu = spuMap.get(id);
            if (spu == null) {
                throw exception(SPU_NOT_EXISTS);
            }
            if (!ProductSpuStatusEnum.isEnable(spu.getStatus())) {
                throw exception(SPU_NOT_ENABLE, spu.getName());
            }
        });
        return list;
    }

    /**
     * 校验商品分类是否合法
     *
     * @param id 商品分类 Id
     */
    private void validateCategory(Long id) {
        categoryService.validateCategory(id);
        // 校验层级
        if (categoryService.getCategoryLevel(id) < CATEGORY_LEVEL) {
            throw exception(SPU_SAVE_FAIL_CATEGORY_LEVEL_ERROR);
        }
    }

    /**
     * 基于 SKU 的信息，初始化 SPU 的信息
     * 主要是计数相关的字段，例如说市场价、最大最小价、库存等等
     *
     * @param spu  商品 SPU
     * @param skus 商品 SKU 数组
     */
    private void initSpuFromSkus(ProductSpuDO spu, List<ProductSkuSaveReqVO> skus) {
        // sku 单价最低的商品的价格
        spu.setPrice(getMinValue(skus, ProductSkuSaveReqVO::getPrice));
        // sku 单价最低的商品的市场价格
        spu.setMarketPrice(getMinValue(skus, ProductSkuSaveReqVO::getMarketPrice));
        // sku 单价最低的商品的成本价格
        spu.setCostPrice(getMinValue(skus, ProductSkuSaveReqVO::getCostPrice));
        // skus 库存总数
        spu.setStock(getSumValue(skus, ProductSkuSaveReqVO::getStock, Integer::sum));
        // 若是 spu 已有状态则不处理
        if (spu.getStatus() == null) {
            spu.setStatus(SpuStatusEnum.ENABLE.getStatus()); // 默认状态为上架
            spu.setSalesCount(0); // 默认商品销量
            spu.setBrowseCount(0); // 默认商品浏览量
        }
    }

    /**
     * 校验 SPU 是否存在
     *
     * @param id SPU Id
     * @return SPU
     */
    private ProductSpuDO validateSpuExists(Long id) {
        ProductSpuDO spuDO = spuMapper.selectById(id);
        if (spuDO == null) {
            throw exception(SPU_NOT_EXISTS);
        }
        return spuDO;
    }
}
