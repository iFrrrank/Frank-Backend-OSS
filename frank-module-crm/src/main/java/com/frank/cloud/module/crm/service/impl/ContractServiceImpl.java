package com.frank.cloud.module.crm.service.impl;

import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.api.BpmProcessInstanceApi;
import com.frank.cloud.module.crm.mapper.ContractMapper;
import com.frank.cloud.module.crm.mapper.ContractProductMapper;
import com.frank.cloud.module.crm.service.BusinessService;
import com.frank.cloud.module.crm.service.ContactService;
import com.frank.cloud.module.crm.service.ContractConfigService;
import com.frank.cloud.module.crm.service.ContractService;
import com.frank.cloud.module.crm.service.CustomerService;
import com.frank.cloud.module.crm.service.PermissionService;
import com.frank.cloud.module.crm.service.ProductService;
import com.frank.cloud.module.crm.service.ReceivableService;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class ContractServiceImpl implements ContractService {

    /**
     * BPM 合同审批流程标识
     */
    public static final String BPM_PROCESS_DEFINITION_KEY = "crm-contract-audit";

    @Resource
    private ContractMapper contractMapper;

    @Resource
    private ContractProductMapper contractProductMapper;

    @Resource
    private PermissionService permissionService;

    @Resource
    private ProductService productService;

    @Resource
    private CustomerService customerService;

    @Resource
    private BusinessService businessService;

    @Resource
    private ContactService contactService;

    @Resource
    private ContractConfigService contractConfigService;

    @Resource
    @Lazy
    private ReceivableService receivableService;

    @Resource
    private AdminUserApi adminUserApi;

    @Resource
    private BpmProcessInstanceApi bpmProcessInstanceApi;

    /**
     * 通过商机 Id 获取关联客户的合同数量
     *
     * @param businessId 商机 Id
     * @return 合同数量
     */
    @Override
    public Long getContractCountByBusinessId(Long businessId) {
        return contractMapper.selectCountByBusinessId(businessId);
    }

    /**
     * 查询属于某个联系人的合同数量
     *
     * @param contactId 联系人 Id
     * @return 合同数量
     */
    @Override
    public Long getContractCountByContactId(Long contactId) {
        return contractMapper.selectCountByContactId(contactId);
    }
}
