package com.frank.cloud.module.crm.service;

import com.frank.cloud.module.crm.entity.CustomerDO;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

public interface CustomerService {

    /**
     * 获取客户详情
     *
     * @param id 客户 Id
     * @return 客户
     */
    CustomerDO getCustomer(Long id);

    /**
     * 校验客户是否存在
     *
     * @param id 客户 Id
     */
    void validateCustomer(Long id);

    /**
     * 获取客户 Map
     *
     * @param ids 客户 Ids
     * @return 客户 Map
     */
    default Map<Long, CustomerDO> getCustomerMap(Collection<Long> ids) {
        return convertMap(getCustomerList(ids), CustomerDO::getId);
    }

    /**
     * 获取客户列表
     *
     * @param ids 客户 Ids
     * @return 客户列表
     */
    List<CustomerDO> getCustomerList(Collection<Long> ids);
}
