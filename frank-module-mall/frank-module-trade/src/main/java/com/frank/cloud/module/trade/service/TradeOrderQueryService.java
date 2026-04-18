package com.frank.cloud.module.trade.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.trade.entity.TradeOrderDO;
import com.frank.cloud.module.trade.entity.TradeOrderItemDO;
import com.frank.cloud.module.trade.entity.vo.TradeOrderPageReqVO;
import com.frank.cloud.module.trade.entity.vo.TradeOrderSummaryRespVO;
import com.frank.cloud.module.trade.framework.delivery.core.client.dto.ExpressTrackRespDTO;

import java.util.Collection;
import java.util.List;

import static java.util.Collections.singleton;

public interface TradeOrderQueryService {

    /**
     * 获取交易订单
     *
     * @param orderId 交易订单编号
     * @return 交易订单
     */
    TradeOrderDO getOrder(Long orderId);

    /**
     * 获取交易订单项
     *
     * @param orderItemId 交易订单项 Id
     * @return 交易订单项
     */
    TradeOrderItemDO getOrderItem(Long orderItemId);

    /**
     * 获取指定用户，指定活动，指定状态的交易订单
     *
     * @param userId                用户 Id
     * @param combinationActivityId 活动 Id
     * @param status                订单状态
     * @return 交易订单
     */
    TradeOrderDO getOrderByUserIdAndStatusAndCombination(Long userId, Long combinationActivityId, Integer status);

    /**
     * 获取交易订单分页列表
     *
     * @param reqVO 交易订单分页请求
     * @return 交易订单分页列表
     */
    PageResult<TradeOrderDO> getOrderPage(TradeOrderPageReqVO reqVO);

    /**
     * 根据交易订单编号查询交易订单项
     *
     * @param orderId 交易订单编号
     * @return 交易订单项数组
     */
    default List<TradeOrderItemDO> getOrderItemListByOrderId(Long orderId) {
        return getOrderItemListByOrderId(singleton(orderId));
    }

    /**
     * 根据交易订单编号数组查询交易订单项
     *
     * @param orderIds 交易订单 Ids
     * @return 交易订单项数组
     */
    List<TradeOrderItemDO> getOrderItemListByOrderId(Collection<Long> orderIds);

    /**
     * 获取交易订单统计
     *
     * @param reqVO 交易订单分页请求
     * @return 交易订单统计
     */
    TradeOrderSummaryRespVO getOrderSummary(TradeOrderPageReqVO reqVO);

    /**
     * 获取订单的物流轨迹
     *
     * @param id 订单编号
     * @return 物流轨迹数组
     */
    List<ExpressTrackRespDTO> getExpressTrackList(Long id);
}
