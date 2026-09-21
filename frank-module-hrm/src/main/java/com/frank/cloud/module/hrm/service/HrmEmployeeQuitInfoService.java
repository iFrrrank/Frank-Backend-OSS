package com.frank.cloud.module.hrm.service;

import com.frank.cloud.module.hrm.entity.HrmEmployeeQuitInfoDO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeQuitInfoSaveReqVO;

import javax.validation.Valid;

public interface HrmEmployeeQuitInfoService {

    /**
     * 删除员工离职信息
     *
     * @param employeeId 员工 Id
     */
    void deleteEmployeeQuitInfo(Long employeeId);

    /**
     * 保存员工离职信息
     *
     * @param saveReqVO 离职信息
     * @return 离职信息 Id
     */
    Long saveEmployeeQuitInfo(@Valid HrmEmployeeQuitInfoSaveReqVO saveReqVO);

    /**
     * 校验员工离职信息是否存在
     *
     * @param employeeId 员工 Id
     * @return 离职信息
     */
    @SuppressWarnings("UnusedReturnValue")
    HrmEmployeeQuitInfoDO validateQuitInfoByEmployeeId(Long employeeId);

    /**
     * 获取员工离职信息
     *
     * @param employeeId 员工 Id
     * @return 离职信息
     */
    HrmEmployeeQuitInfoDO getQuitInfoByEmployeeId(Long employeeId);
}
