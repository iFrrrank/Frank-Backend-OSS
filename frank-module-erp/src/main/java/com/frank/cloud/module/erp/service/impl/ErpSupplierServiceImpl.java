package com.frank.cloud.module.erp.service.impl;

import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.erp.entity.ErpSupplierDO;
import com.frank.cloud.module.erp.entity.vo.ErpSupplierPageReqVO;
import com.frank.cloud.module.erp.entity.vo.ErpSupplierSaveReqVO;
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
     * 创建供应商
     *
     * @param createReqVO 创建供应商请求
     * @return 供应商 Id
     */
    @Override
    public Long createSupplier(ErpSupplierSaveReqVO createReqVO) {
        ErpSupplierDO supplier = BeanUtils.toBean(createReqVO, ErpSupplierDO.class);
        supplierMapper.insert(supplier);
        return supplier.getId();
    }

    /**
     * 更新供应商
     *
     * @param updateReqVO 更新供应商请求
     */
    @Override
    public void updateSupplier(ErpSupplierSaveReqVO updateReqVO) {
        // 校验供应商是否存在
        validateSupplierExists(updateReqVO.getId());
        // 更新
        ErpSupplierDO updateObj = BeanUtils.toBean(updateReqVO, ErpSupplierDO.class);
        supplierMapper.updateById(updateObj);
    }

    /**
     * 删除供应商
     *
     * @param id 供应商 Id
     */
    @Override
    public void deleteSupplier(Long id) {
        // 校验供应商是否存在
        validateSupplierExists(id);
        // 删除
        supplierMapper.deleteById(id);
    }

    /**
     * 获取供应商
     *
     * @param id 供应商 Id
     * @return 供应商
     */
    @Override
    public ErpSupplierDO getSupplier(Long id) {
        return supplierMapper.selectById(id);
    }

    /**
     * 获取供应商分页列表
     *
     * @param pageReqVO 供应商分页请求
     * @return 供应商分页列表
     */
    @Override
    public PageResult<ErpSupplierDO> getSupplierPage(ErpSupplierPageReqVO pageReqVO) {
        return supplierMapper.selectPage(pageReqVO);
    }

    /**
     * 获取指定状态的供应商列表
     *
     * @param status 供应商状态
     * @return 供应商列表
     */
    @Override
    public List<ErpSupplierDO> getSupplierListByStatus(Integer status) {
        return supplierMapper.selectListByStatus(status);
    }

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

    /**
     * 校验供应商是否存在
     *
     * @param id 供应商 Id
     */
    private void validateSupplierExists(Long id) {
        if (supplierMapper.selectById(id) == null) {
            throw exception(SUPPLIER_NOT_EXISTS);
        }
    }
}
