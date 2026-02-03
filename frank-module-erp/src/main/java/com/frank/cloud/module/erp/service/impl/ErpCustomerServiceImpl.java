package com.frank.cloud.module.erp.service.impl;

import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.module.erp.entity.ErpCustomerDO;
import com.frank.cloud.module.erp.mapper.ErpCustomerMapper;
import com.frank.cloud.module.erp.service.ErpCustomerService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CUSTOMER_NOT_ENABLE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CUSTOMER_NOT_EXISTS;

@Service
public class ErpCustomerServiceImpl implements ErpCustomerService {

    @Resource
    private ErpCustomerMapper customerMapper;

    /**
     * 校验客户
     *
     * @param id 客户 Id
     * @return 客户
     */
    @Override
    public ErpCustomerDO validateCustomer(Long id) {
        ErpCustomerDO customer = customerMapper.selectById(id);
        if (customer == null) {
            throw exception(CUSTOMER_NOT_EXISTS);
        }
        if (CommonStatusEnum.isDisable(customer.getStatus())) {
            throw exception(CUSTOMER_NOT_ENABLE, customer.getName());
        }
        return customer;
    }

    /**
     * 获取客户列表
     *
     * @param ids 客户 Ids
     * @return 客户列表
     */
    @Override
    public List<ErpCustomerDO> getCustomerList(Collection<Long> ids) {
        return customerMapper.selectByIds(ids);
    }
}
