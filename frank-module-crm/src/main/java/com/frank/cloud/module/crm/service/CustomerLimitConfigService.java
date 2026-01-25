package com.frank.cloud.module.crm.service;

import com.frank.cloud.module.crm.entity.CustomerLimitConfigDO;

import java.util.List;

public interface CustomerLimitConfigService {

    /**
     * 查询用户对应的配置列表
     *
     * @param type   类型
     * @param userId 用户 Id
     * @return 客户限制配置
     */
    List<CustomerLimitConfigDO> getCustomerLimitConfigListByUserId(Integer type, Long userId);
}
