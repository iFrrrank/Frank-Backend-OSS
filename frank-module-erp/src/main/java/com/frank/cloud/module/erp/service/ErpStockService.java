package com.frank.cloud.module.erp.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.erp.entity.ErpStockDO;
import com.frank.cloud.module.erp.entity.vo.ErpStockPageReqVO;

import javax.validation.Valid;
import java.math.BigDecimal;

public interface ErpStockService {

    /**
     * 增量更新产品库存数量
     *
     * @param productId   产品 Id
     * @param warehouseId 仓库 Id
     * @param count       增量数量：正数，表示增加；负数，表示减少
     * @return 更新后的库存
     */
    BigDecimal updateStockCountIncrement(Long productId, Long warehouseId, BigDecimal count);

    /**
     * 通过产品和仓库获取产品库存
     *
     * @param productId   产品 Id
     * @param warehouseId 仓库 Id
     * @return 产品库存
     */
    ErpStockDO getStock(Long productId, Long warehouseId);

    /**
     * 获取产品库存
     *
     * @param id 产品库存 Id
     * @return 产品库存
     */
    ErpStockDO getStock(Long id);

    /**
     * 获取产品库存分页列表
     *
     * @param pageReqVO 产品库存分页请求
     * @return 产品库存分页列表
     */
    PageResult<ErpStockDO> getStockPage(@Valid ErpStockPageReqVO pageReqVO);

    /**
     * 获取产品库存数量
     * 如果不存在库存记录，则返回 0
     *
     * @param productId 产品 Id
     * @return 产品库存数量
     */
    BigDecimal getStockCount(Long productId);
}
