package com.frank.cloud.module.erp.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.erp.entity.ErpPurchaseReturnDO;
import com.frank.cloud.module.erp.entity.ErpPurchaseReturnItemsDO;
import com.frank.cloud.module.erp.entity.vo.ErpPurchaseReturnPageReqVO;
import com.frank.cloud.module.erp.entity.vo.ErpPurchaseReturnSaveReqVO;

import javax.validation.Valid;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;

public interface ErpPurchaseReturnService {

    /**
     * 创建采购退货
     *
     * @param createReqVO 采购退货请求
     * @return 采购退货 Id
     */
    Long createPurchaseReturn(@Valid ErpPurchaseReturnSaveReqVO createReqVO);

    /**
     * 更新采购退货
     *
     * @param updateReqVO 更新采购退货请求
     */
    void updatePurchaseReturn(@Valid ErpPurchaseReturnSaveReqVO updateReqVO);

    /**
     * 更新采购退货状态
     *
     * @param id     采购退货 Id
     * @param status 采购退货状态
     */
    void updatePurchaseReturnStatus(Long id, Integer status);

    /**
     * 删除采购退货
     *
     * @param ids 采购退货 Ids
     */
    void deletePurchaseReturn(List<Long> ids);

    /**
     * 获取采购退货
     *
     * @param id 采购退货 Id
     * @return 采购退货
     */
    ErpPurchaseReturnDO getPurchaseReturn(Long id);

    /**
     * 获取采购退货项列表
     *
     * @param returnId 采购退货 Id
     * @return 采购退货项列表
     */
    List<ErpPurchaseReturnItemsDO> getPurchaseReturnItemListByReturnId(Long returnId);

    /**
     * 获取采购退货分页列表
     *
     * @param pageReqVO 采购退货分页请求
     * @return 采购退货分页列表
     */
    PageResult<ErpPurchaseReturnDO> getPurchaseReturnPage(@Valid ErpPurchaseReturnPageReqVO pageReqVO);

    /**
     * 校验采购退货，已经审核通过
     *
     * @param id 采购退货 Id
     * @return 采购退货
     */
    ErpPurchaseReturnDO validatePurchaseReturn(Long id);

    /**
     * 更新采购退货的退款金额
     *
     * @param id          采购退货 Id
     * @param refundPrice 退款金额
     */
    void updatePurchaseReturnRefundPrice(Long id, BigDecimal refundPrice);

    /**
     * 获取采购退货项 List
     *
     * @param returnIds 采购退货 Ids
     * @return 采购退货项 List
     */
    List<ErpPurchaseReturnItemsDO> getPurchaseReturnItemListByReturnIds(Collection<Long> returnIds);
}
