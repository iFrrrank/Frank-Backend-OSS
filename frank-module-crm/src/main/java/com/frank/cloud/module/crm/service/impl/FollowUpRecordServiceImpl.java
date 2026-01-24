package com.frank.cloud.module.crm.service.impl;

import com.frank.cloud.module.crm.mapper.FollowUpRecordMapper;
import com.frank.cloud.module.crm.service.BusinessService;
import com.frank.cloud.module.crm.service.ClueService;
import com.frank.cloud.module.crm.service.ContactService;
import com.frank.cloud.module.crm.service.ContractService;
import com.frank.cloud.module.crm.service.CustomerService;
import com.frank.cloud.module.crm.service.FollowUpRecordService;
import com.frank.cloud.module.crm.service.PermissionService;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class FollowUpRecordServiceImpl implements FollowUpRecordService {

    @Resource
    private FollowUpRecordMapper followUpRecordMapper;

    @Resource
    @Lazy
    private PermissionService permissionService;

    @Resource
    @Lazy
    private BusinessService businessService;

    @Resource
    @Lazy
    private ClueService clueService;

    @Resource
    @Lazy
    private ContactService contactService;

    @Resource
    @Lazy
    private ContractService contractService;

    @Resource
    @Lazy
    private CustomerService customerService;

    /**
     * 删除跟进
     *
     * @param bizType 模块类型
     * @param bizId   模块数据 Id
     */
    @Override
    public void deleteFollowUpRecordByBiz(Integer bizType, Long bizId) {
        followUpRecordMapper.deleteByBiz(bizType, bizId);
    }
}
