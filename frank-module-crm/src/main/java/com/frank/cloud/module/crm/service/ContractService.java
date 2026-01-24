package com.frank.cloud.module.crm.service;

public interface ContractService {

    /**
     * 通过商机 Id 获取关联客户的合同数量
     *
     * @param businessId 商机 Id
     * @return 合同数量
     */
    Long getContractCountByBusinessId(Long businessId);
}
