package com.frank.cloud.module.erp.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.erp.entity.ErpFinanceReceiptDO;
import com.frank.cloud.module.erp.entity.ErpFinanceReceiptItemDO;
import com.frank.cloud.module.erp.entity.vo.ErpFinanceReceiptPageReqVO;
import com.frank.cloud.module.erp.entity.vo.ErpFinanceReceiptSaveReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;

public interface ErpFinanceReceiptService {

    /**
     * 创建收款单
     *
     * @param createReqVO 创建收款单请求
     * @return 收款单 Id
     */
    Long createFinanceReceipt(@Valid ErpFinanceReceiptSaveReqVO createReqVO);

    /**
     * 更新收款单
     *
     * @param updateReqVO 更新收款单请求
     */
    void updateFinanceReceipt(@Valid ErpFinanceReceiptSaveReqVO updateReqVO);

    /**
     * 更新收款单状态
     *
     * @param id     收款单 Id
     * @param status 收款单状态
     */
    void updateFinanceReceiptStatus(Long id, Integer status);

    /**
     * 删除收款单
     *
     * @param ids 收款单 Ids
     */
    void deleteFinanceReceipt(List<Long> ids);

    /**
     * 获取收款单
     *
     * @param id 收款单 Id
     * @return 收款单
     */
    ErpFinanceReceiptDO getFinanceReceipt(Long id);

    /**
     * 获取收款单项列表
     *
     * @param receiptId 收款单 Id
     * @return 收款单项列表
     */
    List<ErpFinanceReceiptItemDO> getFinanceReceiptItemListByReceiptId(Long receiptId);

    /**
     * 获取收款单分页列表
     *
     * @param pageReqVO 收款单分页请求
     * @return 收款单分页列表
     */
    PageResult<ErpFinanceReceiptDO> getFinanceReceiptPage(ErpFinanceReceiptPageReqVO pageReqVO);

    /**
     * 获取收款单项 List
     *
     * @param receiptIds 收款单 Ids
     * @return 收款单项 List
     */
    List<ErpFinanceReceiptItemDO> getFinanceReceiptItemListByReceiptIds(Collection<Long> receiptIds);
}
