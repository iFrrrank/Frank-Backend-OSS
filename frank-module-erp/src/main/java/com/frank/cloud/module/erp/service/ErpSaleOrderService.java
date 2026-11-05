package com.frank.cloud.module.erp.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.erp.entity.ErpSaleOrderDO;
import com.frank.cloud.module.erp.entity.ErpSaleOrderItemsDO;
import com.frank.cloud.module.erp.entity.vo.ErpSaleOrderPageReqVO;
import com.frank.cloud.module.erp.entity.vo.ErpSaleOrderSaveReqVO;

import javax.validation.Valid;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public interface ErpSaleOrderService {

    /**
     * 创建销售订单
     *
     * @param createReqVO 创建销售订单请求
     * @return 销售订单 Id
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

    /**
     * 校验销售订单是否已经通过审核
     *
     * @param id 订单号
     * @return 销售订单
     */
    ErpSaleOrderDO validateSaleOrder(Long id);

    /**
     * 更新销售订单的出库数量
     *
     * @param id          订单号
     * @param outCountMap 出库数量 Map：key 销售订单项 Id；value 出库数量
     */
    void updateSaleOrderOutCount(Long id, Map<Long, BigDecimal> outCountMap);

    /**
     * 更新销售订单的退货数量
     *
     * @param orderId        订单号
     * @param returnCountMap 退货数量 Map：key 销售订单项 Id；value 退货数量
     */
    void updateSaleOrderReturnCount(Long orderId, Map<Long, BigDecimal> returnCountMap);
}
