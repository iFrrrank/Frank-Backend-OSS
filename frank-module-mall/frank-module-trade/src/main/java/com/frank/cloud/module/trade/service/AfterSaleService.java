package com.frank.cloud.module.trade.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.trade.entity.AfterSaleDO;
import com.frank.cloud.module.trade.entity.vo.AfterSaleDisagreeReqVO;
import com.frank.cloud.module.trade.entity.vo.AfterSalePageReqVO;
import com.frank.cloud.module.trade.entity.vo.AfterSaleRefuseReqVO;

import javax.validation.Valid;

public interface AfterSaleService {

    /**
     * 获取售后订单分页列表
     *
     * @param pageVO 售后订单分页请求
     * @return 售后订单分页列表
     */
    PageResult<AfterSaleDO> getAfterSalePage(@Valid AfterSalePageReqVO pageVO);

    /**
     * 获取售后单详情
     *
     * @param id 售后单 Id
     * @return 售后单详情
     */
    AfterSaleDO getAfterSale(Long id);

    /**
     * 是否同意售后
     *
     * @param userId 用户 Id
     * @param id     售后单 Id
     */
    void agreeAfterSale(Long userId, Long id);

    /**
     * 是否拒绝售后
     *
     * @param userId        用户 Id
     * @param disagreeReqVO 拒绝售后请求
     */
    void disagreeAfterSale(Long userId, AfterSaleDisagreeReqVO disagreeReqVO);

    /**
     * 是否确认收货
     *
     * @param userId 用户 Id
     * @param id     售后单 Id
     */
    void receiveAfterSale(Long userId, Long id);

    /**
     * 是否拒绝收货
     *
     * @param userId      用户 Id
     * @param refuseReqVO 拒绝收货请求
     */
    void refuseAfterSale(Long userId, AfterSaleRefuseReqVO refuseReqVO);

    /**
     * 是否确认退款
     *
     * @param userId 用户 Id
     * @param userIp 用户 IP
     * @param id     售后单 Id
     */
    void refundAfterSale(Long userId, String userIp, Long id);

    /**
     * 更新售后订单状态为已退款
     * 由 pay-module 支付服务，进行回调，参见 PayNotifyJob
     *
     * @param id          售后单 Id
     * @param orderId     订单编号
     * @param payRefundId 支付退款编号
     */
    void updateAfterSaleRefunded(Long id, Long orderId, Long payRefundId);
}
