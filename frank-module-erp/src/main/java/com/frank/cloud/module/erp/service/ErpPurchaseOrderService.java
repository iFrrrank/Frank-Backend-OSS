package com.frank.cloud.module.erp.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.erp.entity.ErpPurchaseOrderDO;
import com.frank.cloud.module.erp.entity.ErpPurchaseOrderItemsDO;
import com.frank.cloud.module.erp.entity.vo.ErpPurchaseOrderPageReqVO;
import com.frank.cloud.module.erp.entity.vo.ErpPurchaseOrderSaveReqVO;

import javax.validation.Valid;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public interface ErpPurchaseOrderService {

    /**
     * 创建采购订单
     *
     * @param createReqVO 创建采购订单请求
     * @return 采购订单 Id
     */
    Long createPurchaseOrder(@Valid ErpPurchaseOrderSaveReqVO createReqVO);

    /**
     * 更新采购订单
     *
     * @param updateReqVO 更新采购订单请求
     */
    void updatePurchaseOrder(@Valid ErpPurchaseOrderSaveReqVO updateReqVO);

    /**
     * 更新采购订单状态
     *
     * @param id     采购订单 Id
     * @param status 采购订单状态
     */
    void updatePurchaseOrderStatus(Long id, Integer status);

    /**
     * 删除采购订单
     *
     * @param ids 采购订单 Ids
     */
    void deletePurchaseOrder(List<Long> ids);

    /**
     * 获取采购订单
     *
     * @param id 采购订单 Id
     * @return 采购订单
     */
    ErpPurchaseOrderDO getPurchaseOrder(Long id);

    /**
     * 获取采购订单项列表
     *
     * @param id 采购订单 Id
     * @return 采购订单项列表
     */
    List<ErpPurchaseOrderItemsDO> getPurchaseOrderItemListByOrderId(Long id);

    /**
     * 获取采购订单分页列表
     *
     * @param pageReqVO 采购订单分页请求
     * @return 采购订单分页列表
     */
    PageResult<ErpPurchaseOrderDO> getPurchaseOrderPage(@Valid ErpPurchaseOrderPageReqVO pageReqVO);

    /**
     * 校验采购订单是否已经通过审核
     *
     * @param id 采购订单 Id
     * @return 采购订单
     */
    ErpPurchaseOrderDO validatePurchaseOrder(Long id);

    /**
     * 更新采购订单的入库数量
     *
     * @param id         采购订单 Id
     * @param inCountMap 入库数量 Map：key 采购订单项 Id；value 入库数量
     */
    void updatePurchaseOrderInCount(Long id, Map<Long, BigDecimal> inCountMap);

    /**
     * 获取采购订单项 List
     *
     * @param orderIds 采购订单 Ids
     * @return 采购订单项 List
     */
    List<ErpPurchaseOrderItemsDO> getPurchaseOrderItemListByOrderIds(Collection<Long> orderIds);

    /**
     * 更新采购订单的退货数量
     *
     * @param orderId        采购订单 Id
     * @param returnCountMap 退货数量 Map：key 采购订单项 Id；value 退货数量
     */
    void updatePurchaseOrderReturnCount(Long orderId, Map<Long, BigDecimal> returnCountMap);
}
