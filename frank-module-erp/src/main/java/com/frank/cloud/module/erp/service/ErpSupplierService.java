package com.frank.cloud.module.erp.service;

import com.frank.cloud.module.erp.entity.ErpSupplierDO;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

public interface ErpSupplierService {

    /**
     * 校验供应商
     *
     * @param id 供应商 Id
     * @return 供应商
     */
    ErpSupplierDO validateSupplier(Long id);

    /**
     * 获取供应商 Map
     *
     * @param ids 供应商 Ids
     * @return 供应商 Map
     */
    default Map<Long, ErpSupplierDO> getSupplierMap(Collection<Long> ids) {
        return convertMap(getSupplierList(ids), ErpSupplierDO::getId);
    }

    /**
     * 获取供应商列表
     *
     * @param ids 供应商 Ids
     * @return 供应商列表
     */
    List<ErpSupplierDO> getSupplierList(Collection<Long> ids);
}
