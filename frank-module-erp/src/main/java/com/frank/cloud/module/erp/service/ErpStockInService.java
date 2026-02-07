package com.frank.cloud.module.erp.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.erp.entity.ErpStockInDO;
import com.frank.cloud.module.erp.entity.ErpStockInItemDO;
import com.frank.cloud.module.erp.entity.vo.ErpStockInPageReqVO;
import com.frank.cloud.module.erp.entity.vo.ErpStockInSaveReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;

public interface ErpStockInService {

    /**
     * 创建其它入库单
     *
     * @param createReqVO 创建其它入库单请求
     * @return 入库 Id
     */
    Long createStockIn(@Valid ErpStockInSaveReqVO createReqVO);

    /**
     * 更新其它入库单
     *
     * @param updateReqVO 更新其它入库单请求
     */
    void updateStockIn(@Valid ErpStockInSaveReqVO updateReqVO);

    /**
     * 更新其它入库单状态
     *
     * @param id     入库单 Id
     * @param status 入库单状态
     */
    void updateStockInStatus(Long id, Integer status);

    /**
     * 删除其它入库单
     *
     * @param ids 入库单 Ids
     */
    void deleteStockIn(List<Long> ids);

    /**
     * 获取其它入库单
     *
     * @param id 入库单 Id
     * @return 入库单
     */
    ErpStockInDO getStockIn(Long id);

    /**
     * 获取其它入库单项列表
     *
     * @param id 入库 Id
     * @return 其它入库单项列表
     */
    List<ErpStockInItemDO> getStockInItemListByInId(Long id);

    /**
     * 获取其它入库单分页列表
     *
     * @param pageReqVO 入库单分页请求
     * @return 入库单分页列表
     */
    PageResult<ErpStockInDO> getStockInPage(@Valid ErpStockInPageReqVO pageReqVO);

    /**
     * 获取其它入库单项 List
     *
     * @param inIds 入库 Ids
     * @return 其它入库单项 List
     */
    List<ErpStockInItemDO> getStockInItemListByInIds(Collection<Long> inIds);
}
