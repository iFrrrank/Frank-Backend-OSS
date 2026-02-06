package com.frank.cloud.module.erp.service;

import com.frank.cloud.module.erp.entity.ErpWarehouseDO;

public interface ErpWarehouseService {

    /**
     * 获取仓库
     *
     * @param id 仓库 Id
     * @return 仓库
     */
    ErpWarehouseDO getWarehouse(Long id);
}
