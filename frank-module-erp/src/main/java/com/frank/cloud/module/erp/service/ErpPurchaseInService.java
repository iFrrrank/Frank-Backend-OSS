package com.frank.cloud.module.erp.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.erp.entity.ErpPurchaseInDO;
import com.frank.cloud.module.erp.entity.ErpPurchaseInItemsDO;
import com.frank.cloud.module.erp.entity.vo.ErpPurchaseInPageReqVO;
import com.frank.cloud.module.erp.entity.vo.ErpPurchaseInSaveReqVO;

import javax.validation.Valid;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;

public interface ErpPurchaseInService {

    /**
     * 创建采购入库
     *
     * @param createReqVO 采购入库请求
     * @return 采购入库 Id
     */
    Long createPurchaseIn(@Valid ErpPurchaseInSaveReqVO createReqVO);

    /**
     * 更新采购入库
     *
     * @param updateReqVO 更新采购入库请求
     */
    void updatePurchaseIn(@Valid ErpPurchaseInSaveReqVO updateReqVO);

    /**
     * 更新采购入库状态
     *
     * @param id     采购入库 Id
     * @param status 采购入库状态
     */
    void updatePurchaseInStatus(Long id, Integer status);

    /**
     * 删除采购入库
     *
     * @param ids 采购入库 Ids
     */
    void deletePurchaseIn(List<Long> ids);

    /**
     * 获取采购入库
     *
     * @param id 采购入库 Id
     * @return 采购入库
     */
    ErpPurchaseInDO getPurchaseIn(Long id);

    /**
     * 获取采购入库项列表
     *
     * @param id 采购入库 Id
     * @return 采购入库项列表
     */
    List<ErpPurchaseInItemsDO> getPurchaseInItemListByInId(Long id);

    /**
     * 获取采购入库分页列表
     *
     * @param pageReqVO 采购入库分页请求
     * @return 采购入库分页列表
     */
    PageResult<ErpPurchaseInDO> getPurchaseInPage(ErpPurchaseInPageReqVO pageReqVO);

    /**
     * 获取采购入库项 List
     *
     * @param ids 采购入库 Ids
     * @return 采购入库项 List
     */
    List<ErpPurchaseInItemsDO> getPurchaseInItemListByInIds(Collection<Long> ids);

    /**
     * 校验采购入库，已经审核通过
     *
     * @param id 采购 Id
     * @return 采购入库
     */
    ErpPurchaseInDO validatePurchaseIn(Long id);

    /**
     * 更新采购入库的付款金额
     *
     * @param id           采购入库 Id
     * @param paymentPrice 付款金额
     */
    void updatePurchaseInPaymentPrice(Long id, BigDecimal paymentPrice);
}
