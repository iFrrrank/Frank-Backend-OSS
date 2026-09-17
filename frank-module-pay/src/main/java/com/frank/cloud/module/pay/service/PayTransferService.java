package com.frank.cloud.module.pay.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.api.dto.PayTransferCreateReqDTO;
import com.frank.cloud.module.api.dto.PayTransferCreateRespDTO;
import com.frank.cloud.module.pay.entity.PayTransferDO;
import com.frank.cloud.module.pay.entity.vo.PayTransferPageReqVO;
import com.frank.cloud.module.pay.framework.pay.core.client.dto.transfer.PayTransferRespDTO;

import javax.validation.Valid;

public interface PayTransferService {

    /**
     * 创建转账单，并发起转账
     *
     * @param reqDTO 创建转账单请求
     * @return 转账单编号
     */
    PayTransferCreateRespDTO createTransfer(@Valid PayTransferCreateReqDTO reqDTO);

    /**
     * 支付渠道的转账通知
     *
     * @param channelId 支付渠道 Id
     * @param notify    通知
     */
    void notifyTransfer(Long channelId, PayTransferRespDTO notify);

    /**
     * 获取转账单
     *
     * @param id 转账单 Id
     * @return 转账单
     */
    PayTransferDO getTransfer(Long id);

    /**
     * 根据转账单号获取转账单
     *
     * @param no 转账单号
     * @return 转账单
     */
    PayTransferDO getTransferByNo(String no);

    /**
     * 获取转账订单分页列表
     *
     * @param pageVO 转账订单分页请求
     * @return 转账订单分页列表
     */
    PageResult<PayTransferDO> getTransferPage(PayTransferPageReqVO pageVO);
}
