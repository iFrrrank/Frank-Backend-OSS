package com.frank.cloud.module.crm.service;

import com.frank.cloud.module.crm.entity.CrmCustomerPoolConfigDO;
import com.frank.cloud.module.crm.entity.vo.CrmCustomerPoolConfigSaveReqVO;

import javax.validation.Valid;

public interface CrmCustomerPoolConfigService {

    /**
     * 获取客户公海配置
     *
     * @return 客户公海配置
     */
    CrmCustomerPoolConfigDO getCustomerPoolConfig();

    /**
     * 更新客户公海规则设置
     *
     * @param updateReqVO 更新客户公海规则设置请求
     */
    void updateCustomerPoolConfig(@Valid CrmCustomerPoolConfigSaveReqVO updateReqVO);
}
