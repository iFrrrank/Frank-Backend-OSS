package com.frank.cloud.module.erp.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.erp.entity.ErpSaleReturnDO;
import com.frank.cloud.module.erp.entity.ErpSaleReturnItemsDO;
import com.frank.cloud.module.erp.entity.vo.ErpSaleReturnPageReqVO;
import com.frank.cloud.module.erp.entity.vo.ErpSaleReturnSaveReqVO;

import javax.validation.Valid;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;

public interface ErpSaleReturnService {

    /**
     * 创建销售退货
     *
     * @param createReqVO 创建销售退货请求
     * @return 销售退货 Id
     */
    Long createSaleReturn(@Valid ErpSaleReturnSaveReqVO createReqVO);

    /**
     * 更新销售退货
     *
     * @param updateReqVO 更新销售退货请求
     */
    void updateSaleReturn(@Valid ErpSaleReturnSaveReqVO updateReqVO);

    /**
     * 更新销售退货状态
     *
     * @param id     销售退货 Id
     * @param status 销售退货状态
     */
    void updateSaleReturnStatus(Long id, Integer status);

    /**
     * 删除销售退货
     *
     * @param ids 销售退货 Ids
     */
    void deleteSaleReturn(List<Long> ids);

    /**
     * 获取销售退货
     *
     * @param id 销售退货 Id
     * @return 销售退货
     */
    ErpSaleReturnDO getSaleReturn(Long id);

    /**
     * 获取销售退货项列表
     *
     * @param id 销售退货 Id
     * @return 销售退货项列表
     */
    List<ErpSaleReturnItemsDO> getSaleReturnItemListByReturnId(Long id);

    /**
     * 获取销售退货分页列表
     *
     * @param pageReqVO 销售退货分页请求
     * @return 销售退货分页列表
     */
    PageResult<ErpSaleReturnDO> getSaleReturnPage(@Valid ErpSaleReturnPageReqVO pageReqVO);

    /**
     * 获取销售退货项 List
     *
     * @param returnIds 销售退货 Ids
     * @return 销售退货项 List
     */
    List<ErpSaleReturnItemsDO> getSaleReturnItemListByReturnIds(Collection<Long> returnIds);

    /**
     * 更新销售退货的退款金额
     *
     * @param id          销售退货 Id
     * @param refundPrice 退款金额
     */
    void updateSaleReturnRefundPrice(Long id, BigDecimal refundPrice);

    /**
     * 校验销售退货，已经审核通过
     *
     * @param id 销售退货 Id
     * @return 销售退货
     */
    ErpSaleReturnDO validateSaleReturn(Long id);
}
