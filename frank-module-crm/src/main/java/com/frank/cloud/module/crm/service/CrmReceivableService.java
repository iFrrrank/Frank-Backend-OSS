package com.frank.cloud.module.crm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.crm.entity.CrmCustomerDO;
import com.frank.cloud.module.crm.entity.CrmReceivableDO;
import com.frank.cloud.module.crm.entity.vo.CrmReceivablePageReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmReceivableSaveReqVO;

import javax.validation.Valid;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

public interface CrmReceivableService {

    /**
     * 创建回款
     *
     * @param createReqVO 创建回款请求
     * @return 回款 Id
     */
    Long createReceivable(@Valid CrmReceivableSaveReqVO createReqVO);

    /**
     * 更新回款
     *
     * @param updateReqVO 更新回款请求
     */
    void updateReceivable(@Valid CrmReceivableSaveReqVO updateReqVO);

    /**
     * 删除回款
     *
     * @param id 回款 Id
     */
    void deleteReceivable(Long id);

    /**
     * 获取回款
     *
     * @param id 回款 Id
     * @return 回款
     */
    CrmReceivableDO getReceivable(Long id);

    /**
     * 获取回款分页列表
     *
     * @param pageReqVO 回款分页请求
     * @param userId    用户 Id
     * @return 回款分页列表
     */
    PageResult<CrmReceivableDO> getReceivablePage(@Valid CrmReceivablePageReqVO pageReqVO, Long userId);

    /**
     * 基于指定客户获取回款分页列表
     * 数据权限：基于 {@link CrmCustomerDO} 读取
     *
     * @param pageReqVO 回款分页请求
     * @return 回款分页列表
     */
    PageResult<CrmReceivableDO> getReceivablePageByCustomerId(CrmReceivablePageReqVO pageReqVO);

    /**
     * 提交回款审批
     *
     * @param id     回款 Id
     * @param userId 用户 Id
     */
    void submitReceivable(Long id, Long userId);

    /**
     * 获取待审核回款数量
     *
     * @param userId 用户 Id
     * @return 待审核回款数量
     */
    Long getAuditReceivableCount(Long userId);

    /**
     * 通过合同 Id 查询回款数量
     *
     * @param contractId 合同 Id
     * @return 回款数量
     */
    Long getReceivableCountByContractId(Long contractId);

    /**
     * 获取合同已回款金额 Map
     *
     * @param contractIds 合同 Ids
     * @return 回款金额 Map
     */
    Map<Long, BigDecimal> getReceivablePriceMapByContractId(Collection<Long> contractIds);

    /**
     * 获取回款 Map
     *
     * @param ids 回款 Id
     * @return 回款 Map
     */
    default Map<Long, CrmReceivableDO> getReceivableMap(Collection<Long> ids) {
        return convertMap(getReceivableList(ids), CrmReceivableDO::getId);
    }

    /**
     * 获取回款列表
     *
     * @param ids 回款 Ids
     * @return 回款列表
     */
    List<CrmReceivableDO> getReceivableList(Collection<Long> ids);
}
