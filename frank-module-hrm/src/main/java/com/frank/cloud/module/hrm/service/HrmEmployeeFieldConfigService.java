package com.frank.cloud.module.hrm.service;


import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeArchiveFieldConfigSaveReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeCreateFieldConfigSaveReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeFieldConfigRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeSaveReqVO;

import java.util.List;
import java.util.Set;

public interface HrmEmployeeFieldConfigService {

    /**
     * 获取新建员工字段配置列表
     *
     * @param entryStatus 员工入职状态
     * @return 新建员工字段配置列表
     */
    List<HrmEmployeeFieldConfigRespVO> getEmployeeCreateFieldConfigList(Integer entryStatus);

    /**
     * 保存新建员工字段配置
     *
     * @param reqVO 保存新建员工字段配置请求
     */
    void saveEmployeeCreateFieldConfig(HrmEmployeeCreateFieldConfigSaveReqVO reqVO);


    /**
     * 校验新建员工请求只包含当前配置可见的字段
     *
     * @param reqVO       员工保存请求
     * @param entryStatus 目标入职状态
     */
    void validateEmployeeCreateFields(HrmEmployeeSaveReqVO reqVO, Integer entryStatus);

    /**
     * 获取员工档案字段配置列表
     *
     * @return 员工档案字段配置列表
     */
    List<HrmEmployeeFieldConfigRespVO> getEmployeeArchiveFieldConfigList();

    /**
     * 保存员工档案字段配置
     *
     * @param reqVO 保存员工档案字段配置请求
     */
    void saveEmployeeArchiveFieldConfig(HrmEmployeeArchiveFieldConfigSaveReqVO reqVO);

    /**
     * 获取员工端可见的档案字段名
     *
     * @return 字段名集合
     */
    Set<String> getVisibleArchiveFieldNames();

    /**
     * 获取允许员工编辑的档案字段名
     *
     * @return 字段名集合
     */
    Set<String> getEditableArchiveFieldNames();
}
