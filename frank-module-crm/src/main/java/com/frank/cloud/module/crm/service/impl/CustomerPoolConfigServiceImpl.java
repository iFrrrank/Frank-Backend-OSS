package com.frank.cloud.module.crm.service.impl;

import com.frank.cloud.module.crm.entity.CustomerPoolConfigDO;
import com.frank.cloud.module.crm.mapper.CustomerPoolConfigMapper;
import com.frank.cloud.module.crm.service.CustomerPoolConfigService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class CustomerPoolConfigServiceImpl implements CustomerPoolConfigService {

    @Resource
    private CustomerPoolConfigMapper customerPoolConfigMapper;

    /**
     * 获取客户公海配置
     *
     * @return 客户公海配置
     */
    @Override
    public CustomerPoolConfigDO getCustomerPoolConfig() {
        return customerPoolConfigMapper.selectOne();
    }
}
