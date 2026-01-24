package com.frank.cloud.module.crm.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.module.crm.entity.CustomerDO;
import com.frank.cloud.module.crm.framework.permission.core.annotations.CrmPermission;
import com.frank.cloud.module.crm.mapper.CustomerMapper;
import com.frank.cloud.module.crm.service.CustomerService;
import com.frank.cloud.module.enums.CrmBizTypeEnum;
import com.frank.cloud.module.enums.CrmPermissionLevelEnum;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CUSTOMER_NOT_EXISTS;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Resource
    private CustomerMapper customerMapper;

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
}
