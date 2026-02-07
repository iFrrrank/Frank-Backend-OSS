package com.frank.cloud.module.erp.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.erp.entity.ErpStockOutDO;
import com.frank.cloud.module.erp.entity.ErpStockOutItemDO;
import com.frank.cloud.module.erp.entity.vo.ErpStockOutPageReqVO;
import com.frank.cloud.module.erp.entity.vo.ErpStockOutSaveReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;

public interface ErpStockOutService {

    /**
     * 创建其它出库单
     *
     * @param createReqVO 创建其它出库单请求
     * @return 出库单 Id
     */
    Long createStockOut(@Valid ErpStockOutSaveReqVO createReqVO);

    /**
     * 更新其它出库单
     *
     * @param updateReqVO 更新其它出库单请求
     */
    void updateStockOut(@Valid ErpStockOutSaveReqVO updateReqVO);

    /**
     * 更新其它出库单状态
     *
     * @param id     出库单 Id
     * @param status 出库单状态
     */
    void updateStockOutStatus(Long id, Integer status);

    /**
     * 删除其它出库单
     *
     * @param ids 其它出库单 Ids
     */
    void deleteStockOut(List<Long> ids);

    /**
     * 获取其它出库单
     *
     * @param id 出库单 Id
     * @return 出库单
     */
    ErpStockOutDO getStockOut(Long id);

    /**
     * 获取其它出库单项列表
     *
     * @param id 出库单 Id
     * @return 其它出库单项列表
     */
    List<ErpStockOutItemDO> getStockOutItemListByOutId(Long id);

    /**
     * 获取其它出库单分页列表
     *
     * @param pageReqVO 出库单分页请求
     * @return 出库单分页列表
     */
    PageResult<ErpStockOutDO> getStockOutPage(@Valid ErpStockOutPageReqVO pageReqVO);

    /**
     * 获取其它出库单项 List
     *
     * @param outIds 出库单 Ids
     * @return 其它出库单项 List
     */
    List<ErpStockOutItemDO> getStockOutItemListByOutIds(Collection<Long> outIds);
}
