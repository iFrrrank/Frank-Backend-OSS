package com.frank.cloud.module.hrm.service;


import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeFieldConfigRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeSaveReqVO;

import java.util.List;

public interface HrmEmployeeFieldConfigService {

    /**
     * 获取新建员工字段配置
     *
     * @param entryStatus 入职状态
     * @return 字段配置列表
     */
    List<HrmEmployeeFieldConfigRespVO> getEmployeeCreateFieldConfigList(Integer entryStatus);

    /**
     * 校验新建员工请求只包含当前配置可见的字段
     *
     * @param reqVO       员工保存请求
     * @param entryStatus 目标入职状态
     */
    void validateEmployeeCreateFields(HrmEmployeeSaveReqVO reqVO, Integer entryStatus);
}
