package com.frank.cloud.module.hrm.service;

import com.frank.cloud.module.hrm.entity.HrmEmployeeEducationExperienceDO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeEducationExperienceSaveReqVO;

import javax.validation.Valid;
import java.util.List;

public interface HrmEmployeeEducationExperienceService {

    /**
     * 创建员工教育经历
     *
     * @param reqVO 创建员工教育经历请求
     * @return 教育经历 Id
     */
    Long createEducationExperience(@Valid HrmEmployeeEducationExperienceSaveReqVO reqVO);

    /**
     * 更新员工教育经历
     *
     * @param reqVO 更新员工教育经历请求
     */
    void updateEducationExperience(@Valid HrmEmployeeEducationExperienceSaveReqVO reqVO);

    /**
     * 删除员工教育经历
     *
     * @param id 教育经历 Id
     */
    void deleteEducationExperience(Long id);

    /**
     * 校验员工教育经历是否存在
     *
     * @param id 教育经历 Id
     * @return 教育经历
     */
    HrmEmployeeEducationExperienceDO validateEducationExperienceExists(Long id);

    /**
     * 获取员工教育经历列表
     *
     * @param employeeId 员工 Id
     * @return 员工教育经历列表
     */
    List<HrmEmployeeEducationExperienceDO> getEducationExperienceListByEmployeeId(Long employeeId);
}
