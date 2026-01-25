package com.frank.cloud.module.crm.service;

public interface ReceivableService {

    /**
     * 通过合同 Id 查询回款数量
     *
     * @param contractId 合同 Id
     * @return 回款数量
     */
    Long getReceivableCountByContractId(Long contractId);
}
