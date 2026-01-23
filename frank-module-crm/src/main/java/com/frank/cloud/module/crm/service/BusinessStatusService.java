package com.frank.cloud.module.crm.service;

import com.frank.cloud.module.crm.entity.BusinessStatusDO;

import java.util.List;

public interface BusinessStatusService {

    /**
     * 获取指定类型的商机状态列表
     *
     * @param typeId 商机状态组 Id
     * @return 商机状态列表
     */
    List<BusinessStatusDO> getBusinessStatusListByTypeId(Long typeId);

    /**
     * 校验商机状态组
     *
     * @param id 商机状态组 Id
     */
    void validateBusinessStatusType(Long id);
}
