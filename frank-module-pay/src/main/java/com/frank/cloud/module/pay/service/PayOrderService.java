package com.frank.cloud.module.pay.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.api.dto.PayOrderCreateReqDTO;
import com.frank.cloud.module.pay.entity.PayOrderDO;
import com.frank.cloud.module.pay.entity.PayOrderExtensionDO;
import com.frank.cloud.module.pay.entity.vo.PayOrderExportReqVO;
import com.frank.cloud.module.pay.entity.vo.PayOrderPageReqVO;
import com.frank.cloud.module.pay.entity.vo.PayOrderSubmitReqVO;
import com.frank.cloud.module.pay.entity.vo.PayOrderSubmitRespVO;
import com.frank.cloud.module.pay.framework.pay.core.client.dto.order.PayOrderRespDTO;

import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import java.util.List;

public interface PayOrderService {

    /**
     * 创建支付单
     *
     * @param reqDTO 创建支付单请求
     * @return 支付单编号
     */
    Long createOrder(@Valid PayOrderCreateReqDTO reqDTO);

    /**
     * 获取支付订单
     *
     * @param id 支付订单号
     * @return 支付订单
     */
    PayOrderDO getOrder(Long id);

    /**
     * 获取支付订单
     *
     * @param appId           应用 Id
     * @param merchantOrderId 商户订单编号
     * @return 支付订单
     */
    PayOrderDO getOrder(Long appId, String merchantOrderId);

    /**
     * 获取指定支付应用的订单数量
     *
     * @param appId 支付应用 Id
     * @return 订单数量
     */
    Long getOrderCountByAppId(Long appId);

    /**
     * 通知支付单成功
     *
     * @param channelId 支付渠道 Id
     * @param notify    通知
     */
    void notifyOrder(Long channelId, PayOrderRespDTO notify);

    /**
     * 同步订单的支付状态
     * 1. Quietly 表示，即使同步失败，也不会抛出异常
     * 2. 什么时候回出现异常？因为是主动同步，可能和支付渠道的异步回调存在并发冲突，导致抛出异常
     *
     * @param id 订单号
     */
    void syncOrderQuietly(Long id);

    /**
     * 获取支付订单详情
     *
     * @param id 支付订单号
     * @return 支付订单
     */
    PayOrderExtensionDO getOrderExtension(Long id);

    /**
     * 提交支付
     * 此时，会发起支付渠道的调用
     *
     * @param reqVO  提交支付请求
     * @param userIp 提交支付 IP
     * @return 提交支付结果
     */
    PayOrderSubmitRespVO submitOrder(@Valid PayOrderSubmitReqVO reqVO, @NotEmpty(message = "提交 IP 不能为空") String userIp);

    /**
     * 获取支付订单分页列表
     *
     * @param pageReqVO 支付订单分页请求
     * @return 支付订单分页列表
     */
    PageResult<PayOrderDO> getOrderPage(PayOrderPageReqVO pageReqVO);

    /**
     * 获取支付订单列表，用于 Excel 导出
     *
     * @param exportReqVO 导出支付订单请求
     * @return 支付订单列表
     */
    List<PayOrderDO> getOrderList(PayOrderExportReqVO exportReqVO);

    /**
     * 获取支付订单
     *
     * @param no 支付订单号
     * @return 支付订单
     */
    PayOrderExtensionDO getOrderExtensionByNo(String no);

    /**
     * 更新支付订单价格
     *
     * @param id       支付单编号
     * @param payPrice 支付单价格
     */
    void updatePayOrderPrice(Long id, Integer payPrice);

    /**
     * 更新支付订单的退款金额
     *
     * @param id              订单编号
     * @param incrRefundPrice 增加的退款金额
     */
    void updateOrderRefundPrice(Long id, Integer incrRefundPrice);
}
