package com.frank.cloud.module.erp.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.erp.entity.ErpStockRecordDO;
import com.frank.cloud.module.erp.entity.bo.ErpStockRecordCreateReqBO;
import com.frank.cloud.module.erp.entity.vo.ErpStockRecordPageReqVO;

import javax.validation.Valid;

public interface ErpStockRecordService {

    /**
     * 创建库存明细
     *
     * @param createReqBO 创建库存明细请求
     */
    void createStockRecord(@Valid ErpStockRecordCreateReqBO createReqBO);

    /**
     * 获取产品库存明细
     *
     * @param id 产品库存明细 Id
     * @return 产品库存明细
     */
    ErpStockRecordDO getStockRecord(Long id);

    /**
     * 获取产品库存明细分页列表
     *
     * @param pageReqVO 产品库存明细分页请求
     * @return 产品库存明细分页列表
     */
    PageResult<ErpStockRecordDO> getStockRecordPage(@Valid ErpStockRecordPageReqVO pageReqVO);
}
