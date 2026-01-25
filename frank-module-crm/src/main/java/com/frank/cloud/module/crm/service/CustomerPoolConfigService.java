package com.frank.cloud.module.crm.service;

import com.frank.cloud.module.crm.entity.CustomerPoolConfigDO;
import com.frank.cloud.module.crm.entity.vo.CustomerPoolConfigSaveReqVO;

import javax.validation.Valid;

public interface CustomerPoolConfigService {

    /**
     * 获取客户公海配置
     *
     * @return 客户公海配置
     */
    CustomerPoolConfigDO getCustomerPoolConfig();

    /**
     * 更新客户公海规则设置
     *
     * @param updateReqVO 更新客户公海规则设置请求
     */
    void updateCustomerPoolConfig(@Valid CustomerPoolConfigSaveReqVO updateReqVO);
}
