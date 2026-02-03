package com.frank.cloud.module.erp.service.impl;

import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.module.erp.entity.ErpSupplierDO;
import com.frank.cloud.module.erp.mapper.ErpSupplierMapper;
import com.frank.cloud.module.erp.service.ErpSupplierService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SUPPLIER_NOT_ENABLE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SUPPLIER_NOT_EXISTS;

@Service
public class ErpSupplierServiceImpl implements ErpSupplierService {

    @Resource
    private ErpSupplierMapper supplierMapper;

    /**
     * 校验供应商
     *
     * @param id 供应商 Id
     * @return 供应商
     */
    @Override
    public ErpSupplierDO validateSupplier(Long id) {
        ErpSupplierDO supplier = supplierMapper.selectById(id);
        if (supplier == null) {
            throw exception(SUPPLIER_NOT_EXISTS);
        }
        if (CommonStatusEnum.isDisable(supplier.getStatus())) {
            throw exception(SUPPLIER_NOT_ENABLE, supplier.getName());
        }
        return supplier;
    }

    /**
     * 获取供应商列表
     *
     * @param ids 供应商 Ids
     * @return 供应商列表
     */
    @Override
    public List<ErpSupplierDO> getSupplierList(Collection<Long> ids) {
        return supplierMapper.selectByIds(ids);
    }
}
