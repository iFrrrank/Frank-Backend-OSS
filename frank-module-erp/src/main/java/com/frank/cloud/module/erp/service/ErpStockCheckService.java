package com.frank.cloud.module.erp.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.erp.entity.ErpStockCheckDO;
import com.frank.cloud.module.erp.entity.ErpStockCheckItemDO;
import com.frank.cloud.module.erp.entity.vo.ErpStockCheckPageReqVO;
import com.frank.cloud.module.erp.entity.vo.ErpStockCheckSaveReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;

public interface ErpStockCheckService {

    /**
     * 创建库存调拨单
     *
     * @param createReqVO 创建库存调拨单请求
     * @return 库存调拨单 Id
     */
    Long createStockCheck(@Valid ErpStockCheckSaveReqVO createReqVO);

    /**
     * 更新库存调拨单
     *
     * @param updateReqVO 更新库存调拨单请求
     */
    void updateStockCheck(@Valid ErpStockCheckSaveReqVO updateReqVO);

    /**
     * 更新库存调拨单状态
     *
     * @param id     库存调拨单 Id
     * @param status 库存调拨单状态
     */
    void updateStockCheckStatus(Long id, Integer status);

    /**
     * 删除库存调拨单
     *
     * @param ids 库存调拨单 Ids
     */
    void deleteStockCheck(List<Long> ids);

    /**
     * 获取库存调拨单
     *
     * @param id 库存调拨单 Id
     * @return 库存调拨单
     */
    ErpStockCheckDO getStockCheck(Long id);

    /**
     * 获取库存盘点单项列表
     *
     * @param id 盘点 Id
     * @return 库存盘点单项列表
     */
    List<ErpStockCheckItemDO> getStockCheckItemListByCheckId(Long id);

    /**
     * 获取库存调拨单分页列表
     *
     * @param pageReqVO 库存调拨单分页请求
     * @return 库存调拨单分页列表
     */
    PageResult<ErpStockCheckDO> getStockCheckPage(@Valid ErpStockCheckPageReqVO pageReqVO);

    /**
     * 获取库存盘点单项 List
     *
     * @param checkIds 盘点 Ids
     * @return 库存盘点单项 List
     */
    List<ErpStockCheckItemDO> getStockCheckItemListByCheckIds(Collection<Long> checkIds);
}
