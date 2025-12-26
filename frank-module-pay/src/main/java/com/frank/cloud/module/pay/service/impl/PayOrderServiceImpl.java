package com.frank.cloud.module.pay.service.impl;

import com.frank.cloud.module.pay.mapper.PayOrderMapper;
import com.frank.cloud.module.pay.service.PayOrderService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class PayOrderServiceImpl implements PayOrderService {

    @Resource
    private PayOrderMapper orderMapper;

    /**
     * 获取指定支付应用的订单数量
     *
     * @param appId 支付应用 Id
     * @return 订单数量
     */
    @Override
    public Long getOrderCountByAppId(Long appId) {
        return orderMapper.selectCountByAppId(appId);
    }
}
