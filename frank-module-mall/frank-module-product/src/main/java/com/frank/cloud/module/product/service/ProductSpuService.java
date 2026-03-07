package com.frank.cloud.module.product.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.product.entity.ProductSpuDO;
import com.frank.cloud.module.product.entity.vo.ProductSpuPageReqVO;
import com.frank.cloud.module.product.entity.vo.ProductSpuSaveReqVO;
import com.frank.cloud.module.product.entity.vo.ProductSpuUpdateStatusReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public interface ProductSpuService {

    /**
     * 创建商品 SPU
     *
     * @param createReqVO 创建商品 SPU 请求
     * @return SPU Id
     */
    Long createSpu(@Valid ProductSpuSaveReqVO createReqVO);

    /**
     * 更新商品 SPU
     *
     * @param updateReqVO 更新商品 SPU 请求
     */
    void updateSpu(@Valid ProductSpuSaveReqVO updateReqVO);

    /**
     * 更新商品 SPU Status
     *
     * @param updateReqVO 更新商品 SPU Status 请求
     */
    void updateSpuStatus(@Valid ProductSpuUpdateStatusReqVO updateReqVO);

    /**
     * 删除商品 SPU
     *
     * @param id 商品 SPU Id
     */
    void deleteSpu(Long id);

    /**
     * 获取商品 SPU 详情
     *
     * @param id             SPU Id
     * @param includeDeleted 是否包含已删除的
     * @return 商品 SPU 详情
     */
    ProductSpuDO getSpu(Long id, boolean includeDeleted);

    /**
     * 获取商品 SPU 详情
     *
     * @param id SPU Id
     * @return 商品 SPU 详情
     */
    ProductSpuDO getSpu(Long id);

    /**
     * 通过商品分类 Id 查询 SPU 数量
     *
     * @param categoryId 商品分类 Id
     * @return SPU 数量
     */
    Long getSpuCountByCategoryId(Long categoryId);

    /**
     * 获取商品 SPU 列表
     *
     * @param ids SPU Ids
     * @return 商品 SPU 列表
     */
    List<ProductSpuDO> getSpuList(Collection<Long> ids);

    /**
     * 获取商品 SPU Map
     *
     * @param ids SPU Ids
     * @return 商品 SPU Map
     */
    Map<Long, ProductSpuDO> getSpuMap(Collection<Long> ids);

    /**
     * 获取指定状态的商品 SPU 列表
     *
     * @param status 商品状态
     * @return 商品 SPU 列表
     */
    List<ProductSpuDO> getSpuListByStatus(Integer status);

    /**
     * 获取商品 SPU 分页列表
     *
     * @param pageVO 商品 SPU 分页请求
     * @return 商品 SPU 分页列表
     */
    PageResult<ProductSpuDO> getSpuPage(@Valid ProductSpuPageReqVO pageVO);

    /**
     * 获取 SPU 列表标签对应的 Count 数量
     *
     * @return SPU 列表标签对应的 Count 数量
     */
    Map<Integer, Long> getTabsCount();

    /**
     * 更新商品 SPU 库存（增量）
     *
     * @param stockIncrCounts SPU Id 与库存变化（增量）的 Map 关系
     */
    void updateSpuStock(Map<Long, Integer> stockIncrCounts);

    /**
     * 校验商品是否有效。如下情况，视为无效：
     * 1. 商品 Id 不存在
     * 2. 商品被禁用
     *
     * @param ids 商品 Ids
     * @return 商品 SPU 列表
     */
    List<ProductSpuDO> validateSpuList(Collection<Long> ids);
}
