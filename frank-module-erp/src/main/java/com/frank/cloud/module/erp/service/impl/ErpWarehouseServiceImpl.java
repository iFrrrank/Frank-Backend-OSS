package com.frank.cloud.module.erp.service.impl;

import com.frank.cloud.module.erp.entity.ErpWarehouseDO;
import com.frank.cloud.module.erp.mapper.ErpWarehouseMapper;
import com.frank.cloud.module.erp.service.ErpWarehouseService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class ErpWarehouseServiceImpl implements ErpWarehouseService {

    @Resource
    private ErpWarehouseMapper warehouseMapper;

    /**
     * 获取仓库
     *
     * @param id 仓库 Id
     * @return 仓库
     */
    @Override
    public ErpWarehouseDO getWarehouse(Long id) {
        return warehouseMapper.selectById(id);
    }
}
