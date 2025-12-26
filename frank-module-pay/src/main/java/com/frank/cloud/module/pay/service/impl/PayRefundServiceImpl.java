package com.frank.cloud.module.pay.service.impl;

import com.frank.cloud.module.pay.mapper.PayRefundMapper;
import com.frank.cloud.module.pay.service.PayRefundService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class PayRefundServiceImpl implements PayRefundService {

    @Resource
    private PayRefundMapper refundMapper;

    /**
     * 获取指定支付应用的退款数量
     *
     * @param appId 支付应用 Id
     * @return 退款数量
     */
    @Override
    public Long getRefundCountByAppId(Long appId) {
        return refundMapper.selectCountByAppId(appId);
    }
}
