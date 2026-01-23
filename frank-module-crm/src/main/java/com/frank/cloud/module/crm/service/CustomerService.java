package com.frank.cloud.module.crm.service;

import com.frank.cloud.module.crm.entity.CustomerDO;

public interface CustomerService {

    /**
     * 获取客户详情
     *
     * @param id 客户 Id
     * @return 客户
     */
    CustomerDO getCustomer(Long id);

    /**
     * 校验客户是否存在
     *
     * @param id 客户 Id
     */
    void validateCustomer(Long id);
}
