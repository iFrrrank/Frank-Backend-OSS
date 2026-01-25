package com.frank.cloud.module.crm.service.impl;

import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.api.BpmProcessInstanceApi;
import com.frank.cloud.module.crm.framework.redis.no.CrmNoRedisDAO;
import com.frank.cloud.module.crm.mapper.ReceivableMapper;
import com.frank.cloud.module.crm.service.ContractService;
import com.frank.cloud.module.crm.service.PermissionService;
import com.frank.cloud.module.crm.service.ReceivablePlanService;
import com.frank.cloud.module.crm.service.ReceivableService;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.Map;

@Service
public class ReceivableServiceImpl implements ReceivableService {

    /**
     * BPM 合同审批流程标识
     */
    public static final String BPM_PROCESS_DEFINITION_KEY = "crm-receivable-audit";

    @Resource
    private ReceivableMapper receivableMapper;

    @Resource
    private CrmNoRedisDAO noRedisDAO;

    @Resource
    private ContractService contractService;

    @Resource
    @Lazy
    private ReceivablePlanService receivablePlanService;

    @Resource
    private PermissionService permissionService;

    @Resource
    private AdminUserApi adminUserApi;

    @Resource
    private BpmProcessInstanceApi bpmProcessInstanceApi;

    /**
     * 通过合同 Id 查询回款数量
     *
     * @param contractId 合同 Id
     * @return 回款数量
     */
    @Override
    public Long getReceivableCountByContractId(Long contractId) {
        return receivableMapper.selectCountByContractId(contractId);
    }

    /**
     * 获取合同已回款金额 Map
     *
     * @param contractIds 合同 Ids
     * @return 回款金额 Map
     */
    @Override
    public Map<Long, BigDecimal> getReceivablePriceMapByContractId(Collection<Long> contractIds) {
        return receivableMapper.selectReceivablePriceMapByContractId(contractIds);
    }
}
