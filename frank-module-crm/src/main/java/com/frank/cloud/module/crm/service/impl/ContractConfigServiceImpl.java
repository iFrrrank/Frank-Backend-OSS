package com.frank.cloud.module.crm.service.impl;

import com.frank.cloud.module.crm.entity.ContractConfigDO;
import com.frank.cloud.module.crm.mapper.ContractConfigMapper;
import com.frank.cloud.module.crm.service.ContractConfigService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class ContractConfigServiceImpl implements ContractConfigService {

    @Resource
    private ContractConfigMapper contractConfigMapper;

    /**
     * 获取合同配置
     *
     * @return 合同配置
     */
    @Override
    public ContractConfigDO getContractConfig() {
        return contractConfigMapper.selectOne();
    }
}
