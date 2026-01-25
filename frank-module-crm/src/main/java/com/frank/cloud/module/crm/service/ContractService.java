package com.frank.cloud.module.crm.service;

import com.frank.cloud.module.crm.entity.vo.ContractSaveReqVO;

import javax.validation.Valid;

public interface ContractService {

    /**
     * 创建合同
     *
     * @param createReqVO 创建合同请求
     * @param userId      用户 Id
     * @return 合同 Id
     */
    Long createContract(@Valid ContractSaveReqVO createReqVO, Long userId);

    /**
     * 更新合同
     *
     * @param updateReqVO 更新合同请求
     */
    void updateContract(@Valid ContractSaveReqVO updateReqVO);

    /**
     * 删除合同
     *
     * @param id 合同 Id
     */
    void deleteContract(Long id);

    /**
     * 通过商机 Id 获取关联客户的合同数量
     *
     * @param businessId 商机 Id
     * @return 合同数量
     */
    Long getContractCountByBusinessId(Long businessId);

    /**
     * 查询属于某个联系人的合同数量
     *
     * @param contactId 联系人 Id
     * @return 合同数量
     */
    Long getContractCountByContactId(Long contactId);
}
