package com.frank.cloud.module.trade.service;

import com.frank.cloud.module.trade.entity.DeliveryExpressDO;

public interface DeliveryExpressService {
    /**
     * 获取快递公司详情
     *
     * @param id 快递公司 Id
     * @return 快递公司
     */
    DeliveryExpressDO getDeliveryExpress(Long id);
}
