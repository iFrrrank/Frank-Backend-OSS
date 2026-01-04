package com.frank.cloud.module.product.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.product.entity.SpuDO;
import com.frank.cloud.module.product.entity.vo.SpuPageReqVO;
import com.frank.cloud.module.product.entity.vo.SpuSaveReqVO;
import com.frank.cloud.module.product.entity.vo.SpuUpdateStatusReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public interface SpuService {

    /**
     * 创建商品 SPU
     *
     * @param createReqVO 创建商品 SPU 请求
     * @return SPU Id
     */
    Long createSpu(@Valid SpuSaveReqVO createReqVO);

    /**
     * 更新商品 SPU
     *
     * @param updateReqVO 更新商品 SPU 请求
     */
    void updateSpu(@Valid SpuSaveReqVO updateReqVO);

    /**
     * 更新商品 SPU Status
     *
     * @param updateReqVO 更新商品 SPU Status 请求
     */
    void updateSpuStatus(@Valid SpuUpdateStatusReqVO updateReqVO);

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
    SpuDO getSpu(Long id, boolean includeDeleted);

    /**
     * 获取商品 SPU 详情
     *
     * @param id SPU Id
     * @return 商品 SPU 详情
     */
    SpuDO getSpu(Long id);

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
    List<SpuDO> getSpuList(Collection<Long> ids);

    /**
     * 获取商品 SPU Map
     *
     * @param ids SPU Ids
     * @return 商品 SPU Map
     */
    Map<Long, SpuDO> getSpuMap(Collection<Long> ids);

    /**
     * 获取指定状态的商品 SPU 列表
     *
     * @param status 商品状态
     * @return 商品 SPU 列表
     */
    List<SpuDO> getSpuListByStatus(Integer status);

    /**
     * 获取商品 SPU 分页列表
     *
     * @param pageVO 商品 SPU 分页请求
     * @return 商品 SPU 分页列表
     */
    PageResult<SpuDO> getSpuPage(@Valid SpuPageReqVO pageVO);

    /**
     * 获取 SPU 列表标签对应的 Count 数量
     *
     * @return SPU 列表标签对应的 Count 数量
     */
    Map<Integer, Long> getTabsCount();
}
