package com.frank.cloud.module.crm.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.crm.entity.CustomerDO;
import com.frank.cloud.module.crm.entity.bo.CustomerCreateReqBO;
import com.frank.cloud.module.crm.entity.bo.PermissionCreateReqBO;
import com.frank.cloud.module.crm.framework.permission.core.annotations.CrmPermission;
import com.frank.cloud.module.crm.mapper.CustomerMapper;
import com.frank.cloud.module.crm.service.BusinessService;
import com.frank.cloud.module.crm.service.ContactService;
import com.frank.cloud.module.crm.service.ContractService;
import com.frank.cloud.module.crm.service.CustomerLimitConfigService;
import com.frank.cloud.module.crm.service.CustomerPoolConfigService;
import com.frank.cloud.module.crm.service.CustomerService;
import com.frank.cloud.module.crm.service.PermissionService;
import com.frank.cloud.module.enums.CrmBizTypeEnum;
import com.frank.cloud.module.enums.CrmPermissionLevelEnum;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CRM_CUSTOMER_CREATE_SUB_TYPE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CRM_CUSTOMER_CREATE_SUCCESS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CRM_CUSTOMER_TYPE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CUSTOMER_NOT_EXISTS;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Resource
    private CustomerMapper customerMapper;

    @Resource
    private PermissionService permissionService;

    @Resource
    private CustomerLimitConfigService customerLimitConfigService;

    @Resource
    @Lazy
    private CustomerPoolConfigService customerPoolConfigService;

    @Resource
    @Lazy
    private ContactService contactService;

    @Resource
    @Lazy
    private BusinessService businessService;

    @Resource
    @Lazy
    private ContractService contractService;

    @Resource
    private AdminUserApi adminUserApi;

    /**
     * 获取客户详情
     *
     * @param id 客户 Id
     * @return 客户
     */
    @Override
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_CUSTOMER, bizId = "#id", level = CrmPermissionLevelEnum.READ)
    public CustomerDO getCustomer(Long id) {
        return customerMapper.selectById(id);
    }

    /**
     * 校验客户是否存在
     *
     * @param id 客户 Id
     */
    @Override
    public void validateCustomer(Long id) {
        validateCustomerExists(id);
    }

    /**
     * 获取客户列表
     *
     * @param ids 客户 Ids
     * @return 客户列表
     */
    @Override
    public List<CustomerDO> getCustomerList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        return customerMapper.selectByIds(ids);
    }

    /**
     * 初始化客户的通用字段
     *
     * @param customer    客户信息
     * @param ownerUserId 负责人编号
     * @return 客户信息 DO
     */
    private static CustomerDO initCustomer(Object customer, Long ownerUserId) {
        return BeanUtils.toBean(customer, CustomerDO.class).setOwnerUserId(ownerUserId).setOwnerTime(LocalDateTime.now());
    }

    /**
     * 校验客户是否存在
     *
     * @param id 客户 Id
     * @return 客户
     */
    private CustomerDO validateCustomerExists(Long id) {
        CustomerDO customerDO = customerMapper.selectById(id);
        if (customerDO == null) {
            throw exception(CUSTOMER_NOT_EXISTS);
        }
        return customerDO;
    }

    /**
     * 创建客户
     *
     * @param customerCreateReq 创建客户请求
     * @param userId            用户 Id
     * @return 客户 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = CRM_CUSTOMER_TYPE, subType = CRM_CUSTOMER_CREATE_SUB_TYPE, bizNo = "{{#customer.id}}", success = CRM_CUSTOMER_CREATE_SUCCESS)
    public Long createCustomer(CustomerCreateReqBO customerCreateReq, Long userId) {
        // 1. 插入客户
        CustomerDO customer = initCustomer(customerCreateReq, userId);
        customerMapper.insert(customer);

        // 2. 创建数据权限
        permissionService.createPermission(new PermissionCreateReqBO().setBizType(CrmBizTypeEnum.CRM_CUSTOMER.getType())
                .setBizId(customer.getId()).setUserId(userId).setLevel(CrmPermissionLevelEnum.OWNER.getLevel()));

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("customer", customer);
        return customer.getId();
    }
}
