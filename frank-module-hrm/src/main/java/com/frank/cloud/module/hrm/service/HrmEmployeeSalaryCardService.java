package com.frank.cloud.module.hrm.service;

import com.frank.cloud.module.hrm.entity.HrmEmployeeSalaryCardDO;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

public interface HrmEmployeeSalaryCardService {

    /**
     * 获取员工工资卡 Map
     *
     * @param employeeIds 员工 Ids
     * @return 员工 Id 与工资卡的映射
     */
    default Map<Long, HrmEmployeeSalaryCardDO> getSalaryCardMap(Collection<Long> employeeIds) {
        return convertMap(getSalaryCardList(employeeIds), HrmEmployeeSalaryCardDO::getEmployeeId);
    }

    /**
     * 获取员工工资卡列表
     *
     * @param employeeIds 员工 Ids
     * @return 员工工资卡列表
     */
    List<HrmEmployeeSalaryCardDO> getSalaryCardList(Collection<Long> employeeIds);
}
