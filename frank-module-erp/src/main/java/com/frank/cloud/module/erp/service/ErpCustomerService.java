package com.frank.cloud.module.erp.service;

import com.frank.cloud.module.erp.entity.ErpCustomerDO;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

public interface ErpCustomerService {

    /**
     * 校验客户
     *
     * @param id 客户 Id
     * @return 客户
     */
    ErpCustomerDO validateCustomer(Long id);

    /**
     * 获取客户 Map
     *
     * @param ids 客户 Ids
     * @return 客户 Map
     */
    default Map<Long, ErpCustomerDO> getCustomerMap(Collection<Long> ids) {
        return convertMap(getCustomerList(ids), ErpCustomerDO::getId);
    }

    /**
     * 获取客户列表
     *
     * @param ids 客户 Ids
     * @return 客户列表
     */
    List<ErpCustomerDO> getCustomerList(Collection<Long> ids);
}
