package com.frank.cloud.module.erp.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.erp.entity.ErpSaleOrderDO;
import com.frank.cloud.module.erp.entity.ErpSaleOrderItemsDO;
import com.frank.cloud.module.erp.entity.vo.ErpSaleOrderPageReqVO;
import com.frank.cloud.module.erp.entity.vo.ErpSaleOrderSaveReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;

public interface ErpSaleOrderService {

    /**
     * 创建销售订单
     *
     * @param createReqVO 创建销售订单请求
     * @return 订单编号
     */
    Long createSaleOrder(@Valid ErpSaleOrderSaveReqVO createReqVO);

    /**
     * 更新销售订单
     *
     * @param updateReqVO 更新销售订单请求
     */
    void updateSaleOrder(@Valid ErpSaleOrderSaveReqVO updateReqVO);

    /**
     * 更新销售订单状态
     *
     * @param id     订单号
     * @param status 订单状态
     */
    void updateSaleOrderStatus(Long id, Integer status);

    /**
     * 删除销售订单
     *
     * @param ids 订单 Ids
     */
    void deleteSaleOrder(List<Long> ids);

    /**
     * 获取销售订单
     *
     * @param id 订单号
     * @return 销售订单
     */
    ErpSaleOrderDO getSaleOrder(Long id);

    /**
     * 获取销售订单项列表
     *
     * @param orderId 订单号
     * @return 销售订单项列表
     */
    List<ErpSaleOrderItemsDO> getSaleOrderItemListByOrderId(Long orderId);

    /**
     * 获取销售订单分页列表
     *
     * @param pageReqVO 销售订单分页请求
     * @return 销售订单分页列表
     */
    PageResult<ErpSaleOrderDO> getSaleOrderPage(@Valid ErpSaleOrderPageReqVO pageReqVO);

    /**
     * 获取销售订单项 List
     *
     * @param orderIds 销售订单 Ids
     * @return 销售订单项 List
     */
    List<ErpSaleOrderItemsDO> getSaleOrderItemListByOrderIds(Collection<Long> orderIds);
}
