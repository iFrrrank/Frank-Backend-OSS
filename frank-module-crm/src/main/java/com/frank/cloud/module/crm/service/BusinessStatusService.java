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

    /**
     * 校验商机状态
     *
     * @param statusTypeId 商机状态组 Id
     * @param statusId     商机状态 Id
     * @return 商机状态
     */
    BusinessStatusDO validateBusinessStatus(Long statusTypeId, Long statusId);

    /**
     * 获取商机状态
     *
     * @param id 商机状态 Id
     * @return 商机状态
     */
    BusinessStatusDO getBusinessStatus(Long id);
}
