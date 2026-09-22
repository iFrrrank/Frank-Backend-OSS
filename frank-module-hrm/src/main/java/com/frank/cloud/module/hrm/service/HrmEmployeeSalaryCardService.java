package com.frank.cloud.module.hrm.service;

import com.frank.cloud.module.hrm.entity.HrmEmployeeSalaryCardDO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeSalaryCardSaveReqVO;

import javax.validation.Valid;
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

    /**
     * 保存员工工资卡
     *
     * @param reqVO 工资卡信息
     * @return 工资卡 Id
     */
    Long saveSalaryCard(@Valid HrmEmployeeSalaryCardSaveReqVO reqVO);

    /**
     * 校验员工工资卡是否存在
     *
     * @param id 工资卡 Id
     * @return 工资卡
     */
    HrmEmployeeSalaryCardDO validateSalaryCardExists(Long id);

    /**
     * 获取员工工资卡
     *
     * @param employeeId 员工 Id
     * @return 员工工资卡
     */
    HrmEmployeeSalaryCardDO getSalaryCardByEmployeeId(Long employeeId);

    /**
     * 删除员工工资卡
     *
     * @param employeeId 员工 Id
     */
    void deleteSalaryCardByEmployeeId(Long employeeId);
}
