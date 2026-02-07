package com.frank.cloud.module.erp.service;

import com.frank.cloud.module.erp.entity.ErpWarehouseDO;

import java.util.Collection;
import java.util.List;

public interface ErpWarehouseService {

    /**
     * 获取仓库
     *
     * @param id 仓库 Id
     * @return 仓库
     */
    ErpWarehouseDO getWarehouse(Long id);

    /**
     * 校验仓库列表的有效性
     *
     * @param ids 仓库列表 Ids
     * @return 仓库列表
     */
    List<ErpWarehouseDO> validWarehouseList(Collection<Long> ids);
}
