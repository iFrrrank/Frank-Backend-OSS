package com.frank.cloud.module.hrm.service;

import com.frank.cloud.module.hrm.entity.HrmInsuranceEmployeeInfoDO;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

public interface HrmInsuranceEmployeeInfoService {

    /**
     * 获取员工参保信息 Map
     *
     * @param employeeIds 员工 Ids
     * @return 员工 Id 与参保信息的映射
     */
    default Map<Long, HrmInsuranceEmployeeInfoDO> getInsuranceEmployeeInfoMap(Collection<Long> employeeIds) {
        return convertMap(getInsuranceEmployeeInfoList(employeeIds), HrmInsuranceEmployeeInfoDO::getEmployeeId);
    }

    /**
     * 获取员工参保信息列表
     *
     * @param employeeIds 员工 Ids
     * @return 员工参保信息列表
     */
    List<HrmInsuranceEmployeeInfoDO> getInsuranceEmployeeInfoList(Collection<Long> employeeIds);
}
