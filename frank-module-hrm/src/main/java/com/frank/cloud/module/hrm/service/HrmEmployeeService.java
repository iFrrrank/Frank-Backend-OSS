package com.frank.cloud.module.hrm.service;

import com.frank.cloud.module.hrm.entity.HrmEmployeeDO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeSaveReqVO;

import javax.validation.Valid;

public interface HrmEmployeeService {

    /**
     * 创建员工档案
     *
     * @param createReqVO 创建员工档案请求
     * @return 员工档案 Id
     */
    Long createEmployee(@Valid HrmEmployeeSaveReqVO createReqVO);

    /**
     * 校验员工档案是否存在
     *
     * @param id 员工档案 Id
     * @return 员工档案
     */
    HrmEmployeeDO validateEmployeeExists(Long id);
}
