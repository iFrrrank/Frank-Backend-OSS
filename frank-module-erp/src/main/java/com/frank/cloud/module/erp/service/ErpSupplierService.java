package com.frank.cloud.module.erp.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.erp.entity.ErpSupplierDO;
import com.frank.cloud.module.erp.entity.vo.ErpSupplierPageReqVO;
import com.frank.cloud.module.erp.entity.vo.ErpSupplierSaveReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

public interface ErpSupplierService {

    /**
     * 创建供应商
     *
     * @param createReqVO 创建供应商请求
     * @return 供应商 Id
     */
    Long createSupplier(@Valid ErpSupplierSaveReqVO createReqVO);

    /**
     * 更新供应商
     *
     * @param updateReqVO 更新供应商请求
     */
    void updateSupplier(@Valid ErpSupplierSaveReqVO updateReqVO);

    /**
     * 删除供应商
     *
     * @param id 供应商 Id
     */
    void deleteSupplier(Long id);

    /**
     * 获取供应商
     *
     * @param id 供应商 Id
     * @return 供应商
     */
    ErpSupplierDO getSupplier(Long id);

    /**
     * 获取供应商分页列表
     *
     * @param pageReqVO 供应商分页请求
     * @return 供应商分页列表
     */
    PageResult<ErpSupplierDO> getSupplierPage(@Valid ErpSupplierPageReqVO pageReqVO);

    /**
     * 获取指定状态的供应商列表
     *
     * @param status 供应商状态
     * @return 供应商列表
     */
    List<ErpSupplierDO> getSupplierListByStatus(Integer status);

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
