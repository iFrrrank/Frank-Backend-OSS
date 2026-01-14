package com.frank.cloud.module.trade.service.impl;

import com.frank.cloud.module.trade.entity.DeliveryExpressDO;
import com.frank.cloud.module.trade.mapper.DeliveryExpressMapper;
import com.frank.cloud.module.trade.service.DeliveryExpressService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class DeliveryExpressServiceImpl implements DeliveryExpressService {

    @Resource
    private DeliveryExpressMapper deliveryExpressMapper;

    /**
     * 获取快递公司详情
     *
     * @param id 快递公司 Id
     * @return 快递公司
     */
    @Override
    public DeliveryExpressDO getDeliveryExpress(Long id) {
        return deliveryExpressMapper.selectById(id);
    }
}
