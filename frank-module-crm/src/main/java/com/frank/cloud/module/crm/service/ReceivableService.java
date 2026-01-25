package com.frank.cloud.module.crm.service;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Map;

public interface ReceivableService {

    /**
     * 通过合同 Id 查询回款数量
     *
     * @param contractId 合同 Id
     * @return 回款数量
     */
    Long getReceivableCountByContractId(Long contractId);

    /**
     * 获取合同已回款金额 Map
     *
     * @param contractIds 合同 Ids
     * @return 回款金额 Map
     */
    Map<Long, BigDecimal> getReceivablePriceMapByContractId(Collection<Long> contractIds);
}
