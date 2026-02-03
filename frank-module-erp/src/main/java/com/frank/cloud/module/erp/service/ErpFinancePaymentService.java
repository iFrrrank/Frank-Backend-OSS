package com.frank.cloud.module.erp.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.erp.entity.ErpFinancePaymentDO;
import com.frank.cloud.module.erp.entity.ErpFinancePaymentItemDO;
import com.frank.cloud.module.erp.entity.vo.ErpFinancePaymentPageReqVO;
import com.frank.cloud.module.erp.entity.vo.ErpFinancePaymentSaveReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;

public interface ErpFinancePaymentService {

    /**
     * 创建付款单
     *
     * @param createReqVO 创建付款单请求
     * @return 付款单 Id
     */
    Long createFinancePayment(@Valid ErpFinancePaymentSaveReqVO createReqVO);

    /**
     * 更新付款单
     *
     * @param updateReqVO 更新付款单请求
     */
    void updateFinancePayment(@Valid ErpFinancePaymentSaveReqVO updateReqVO);

    /**
     * 更新付款单状态
     *
     * @param id     付款单 Id
     * @param status 付款单状态
     */
    void updateFinancePaymentStatus(Long id, Integer status);

    /**
     * 删除付款单
     *
     * @param ids 付款单 Ids
     */
    void deleteFinancePayment(List<Long> ids);

    /**
     * 获取付款单
     *
     * @param id 付款单 Id
     * @return 付款单
     */
    ErpFinancePaymentDO getFinancePayment(Long id);

    /**
     * 获取付款单项列表
     *
     * @param paymentId 付款单 Id
     * @return 付款单项列表
     */
    List<ErpFinancePaymentItemDO> getFinancePaymentItemListByPaymentId(Long paymentId);

    /**
     * 获取付款单分页列表
     *
     * @param pageReqVO 付款单分页请求
     * @return 付款单分页列表
     */
    PageResult<ErpFinancePaymentDO> getFinancePaymentPage(@Valid ErpFinancePaymentPageReqVO pageReqVO);

    /**
     * 获取付款单项 List
     *
     * @param paymentIds 付款单 Ids
     * @return 付款单项 List
     */
    List<ErpFinancePaymentItemDO> getFinancePaymentItemListByPaymentIds(Collection<Long> paymentIds);
}
