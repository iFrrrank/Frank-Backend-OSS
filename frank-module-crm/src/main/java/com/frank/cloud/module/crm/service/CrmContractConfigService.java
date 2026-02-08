package com.frank.cloud.module.crm.service;

import com.frank.cloud.module.crm.entity.CrmContractConfigDO;
import com.frank.cloud.module.crm.entity.vo.CrmContractConfigSaveReqVO;

import javax.validation.Valid;

public interface CrmContractConfigService {

    /**
     * 获取合同配置
     *
     * @return 合同配置
     */
    CrmContractConfigDO getContractConfig();

    /**
     * 保存合同配置
     *
     * @param saveReqVO 合同配置更新请求
     */
    void saveContractConfig(@Valid CrmContractConfigSaveReqVO saveReqVO);
}
