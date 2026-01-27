package com.frank.cloud.module.crm.service;

import com.frank.cloud.module.crm.entity.ReceivablePlanDO;

public interface ReceivablePlanService {

    /**
     * 获取回款计划
     *
     * @param id 回款计划 Id
     * @return 回款计划
     */
    ReceivablePlanDO getReceivablePlan(Long id);

    /**
     * 更新回款计划关联的回款 Id
     *
     * @param id           回款计划 Id
     * @param receivableId 回款 Id
     */
    void updateReceivablePlanReceivableId(Long id, Long receivableId);
}
