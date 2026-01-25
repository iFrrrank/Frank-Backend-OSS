package com.frank.cloud.module.crm.service;

import com.frank.cloud.module.crm.entity.ContractConfigDO;
import com.frank.cloud.module.crm.entity.vo.ContractConfigSaveReqVO;

import javax.validation.Valid;

public interface ContractConfigService {

    /**
     * 获取合同配置
     *
     * @return 合同配置
     */
    ContractConfigDO getContractConfig();

    /**
     * 保存合同配置
     *
     * @param saveReqVO 合同配置更新请求
     */
    void saveContractConfig(@Valid ContractConfigSaveReqVO saveReqVO);
}
