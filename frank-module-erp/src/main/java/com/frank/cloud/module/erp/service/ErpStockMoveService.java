package com.frank.cloud.module.erp.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.erp.entity.ErpStockMoveDO;
import com.frank.cloud.module.erp.entity.ErpStockMoveItemDO;
import com.frank.cloud.module.erp.entity.vo.ErpStockMovePageReqVO;
import com.frank.cloud.module.erp.entity.vo.ErpStockMoveSaveReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;

public interface ErpStockMoveService {

    /**
     * 创建库存调拨单
     *
     * @param createReqVO 创建库存调拨单请求
     * @return 库存调拨单 Id
     */
    Long createStockMove(@Valid ErpStockMoveSaveReqVO createReqVO);

    /**
     * 更新库存调拨单
     *
     * @param updateReqVO 更新库存调拨单请求
     */
    void updateStockMove(@Valid ErpStockMoveSaveReqVO updateReqVO);

    /**
     * 更新库存调拨单状态
     *
     * @param id     库存调拨单 Id
     * @param status 库存调拨单状态
     */
    void updateStockMoveStatus(Long id, Integer status);

    /**
     * 删除库存调拨单
     *
     * @param ids 库存调拨单 Ids
     */
    void deleteStockMove(List<Long> ids);

    /**
     * 获取库存调拨单
     *
     * @param id 库存调拨单 Id
     * @return 库存调拨单
     */
    ErpStockMoveDO getStockMove(Long id);

    /**
     * 获取库存调拨单项列表
     *
     * @param id 调拨 Id
     * @return 库存调拨单项列表
     */
    List<ErpStockMoveItemDO> getStockMoveItemListByMoveId(Long id);

    /**
     * 获取库存调拨单分页列表
     *
     * @param pageReqVO 库存调拨单分页请求
     * @return 库存调拨单分页列表
     */
    PageResult<ErpStockMoveDO> getStockMovePage(@Valid ErpStockMovePageReqVO pageReqVO);

    /**
     * 获取库存调拨单项 List
     *
     * @param moveIds 调拨 Ids
     * @return 库存调拨单项 List
     */
    List<ErpStockMoveItemDO> getStockMoveItemListByMoveIds(Collection<Long> moveIds);
}
