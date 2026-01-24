package com.frank.cloud.module.crm.service.impl;

import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.crm.entity.ContactDO;
import com.frank.cloud.module.crm.framework.permission.core.annotations.CrmPermission;
import com.frank.cloud.module.crm.mapper.ContactMapper;
import com.frank.cloud.module.crm.service.BusinessService;
import com.frank.cloud.module.crm.service.ContactBusinessService;
import com.frank.cloud.module.crm.service.ContactService;
import com.frank.cloud.module.crm.service.ContractService;
import com.frank.cloud.module.crm.service.CustomerService;
import com.frank.cloud.module.crm.service.PermissionService;
import com.frank.cloud.module.enums.CrmBizTypeEnum;
import com.frank.cloud.module.enums.CrmPermissionLevelEnum;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CONTACT_NOT_EXISTS;

@Service
public class ContactServiceImpl implements ContactService {

    @Resource
    private ContactMapper contactMapper;

    @Resource
    private CustomerService customerService;

    @Resource
    private PermissionService permissionService;
    @Resource
    @Lazy
    private ContractService contractService;

    @Resource
    private ContactBusinessService contactBusinessService;

    @Resource
    private BusinessService businessService;

    @Resource
    private AdminUserApi adminUserApi;

    /**
     * 获取联系人详情
     *
     * @param id 联系人 Id
     * @return 联系人
     */
    @Override
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_CONTACT, bizId = "#id", level = CrmPermissionLevelEnum.READ)
    public ContactDO getContact(Long id) {
        return contactMapper.selectById(id);
    }

    /**
     * 校验联系人
     *
     * @param id 联系人 Id
     */
    @Override
    public void validateContact(Long id) {
        validateContactExists(id);
    }

    /**
     * 校验联系人是否存在
     *
     * @param id 联系人 Id
     * @return 联系人
     */
    private ContactDO validateContactExists(Long id) {
        ContactDO contact = contactMapper.selectById(id);
        if (contact == null) {
            throw exception(CONTACT_NOT_EXISTS);
        }
        return contact;
    }
}
