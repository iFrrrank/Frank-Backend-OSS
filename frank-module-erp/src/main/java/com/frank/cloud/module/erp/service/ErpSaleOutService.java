package com.frank.cloud.module.erp.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.erp.entity.ErpSaleOutDO;
import com.frank.cloud.module.erp.entity.ErpSaleOutItemsDO;
import com.frank.cloud.module.erp.entity.vo.ErpSaleOutPageReqVO;
import com.frank.cloud.module.erp.entity.vo.ErpSaleOutSaveReqVO;

import javax.validation.Valid;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;

public interface ErpSaleOutService {

    /**
     * 创建销售出库
     *
     * @param createReqVO 销售出库请求
     * @return 销售出库 Id
     */
    Long createSaleOut(@Valid ErpSaleOutSaveReqVO createReqVO);

    /**
     * 更新销售出库
     *
     * @param updateReqVO 更新销售出库请求
     */
    void updateSaleOut(@Valid ErpSaleOutSaveReqVO updateReqVO);

    /**
     * 更新销售出库状态
     *
     * @param id     销售出库 Id
     * @param status 销售出库状态
     */
    void updateSaleOutStatus(Long id, Integer status);

    /**
     * 删除销售出库
     *
     * @param ids 销售出库 Ids
     */
    void deleteSaleOut(List<Long> ids);

    /**
     * 获取销售出库
     *
     * @param id 销售出库 Id
     * @return 销售出库
     */
    ErpSaleOutDO getSaleOut(Long id);

    /**
     * 获取销售出库项列表
     *
     * @param id 销售出库 Id
     * @return 销售出库项列表
     */
    List<ErpSaleOutItemsDO> getSaleOutItemListByOutId(Long id);

    /**
     * 获取销售出库分页列表
     *
     * @param pageReqVO 销售出库分页请求
     * @return 销售出库分页列表
     */
    PageResult<ErpSaleOutDO> getSaleOutPage(@Valid ErpSaleOutPageReqVO pageReqVO);

    /**
     * 获取销售出库项 List
     *
     * @param outIds 销售出库 Ids
     * @return 销售出库项 List
     */
    List<ErpSaleOutItemsDO> getSaleOutItemListByOutIds(Collection<Long> outIds);

    /**
     * 更新销售出库的收款金额
     *
     * @param id           销售出库 Id
     * @param receiptPrice 收款金额
     */
    void updateSaleInReceiptPrice(Long id, BigDecimal receiptPrice);

    /**
     * 校验销售出库，已经审核通过
     *
     * @param id 销售出库 Id
     * @return 销售出库
     */
    ErpSaleOutDO validateSaleOut(Long id);
}
