package com.frank.cloud.module.hrm.service.impl;

import com.frank.cloud.module.hrm.mapper.HrmEmployeeQuitInfoMapper;
import com.frank.cloud.module.hrm.service.HrmEmployeeQuitInfoService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

@Service
@Validated
public class HrmEmployeeQuitInfoServiceImpl implements HrmEmployeeQuitInfoService {

    @Resource
    private HrmEmployeeQuitInfoMapper quitInfoMapper;

    /**
     *
     * @param employeeId 员工 Id
     */
    @Override
    public void deleteEmployeeQuitInfo(Long employeeId) {
        quitInfoMapper.deleteByEmployeeId(employeeId);
    }
}
