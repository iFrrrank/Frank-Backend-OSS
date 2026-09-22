package com.frank.cloud.module.hrm.service;

import com.frank.cloud.module.hrm.entity.HrmEmployeeWorkExperienceDO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeWorkExperienceSaveReqVO;

import javax.validation.Valid;
import java.util.List;

public interface HrmEmployeeWorkExperienceService {

    /**
     * 创建员工工作经历
     *
     * @param reqVO 创建员工工作经历请求
     * @return 工作经历 Id
     */
    Long createWorkExperience(@Valid HrmEmployeeWorkExperienceSaveReqVO reqVO);

    /**
     * 更新员工工作经历
     *
     * @param reqVO 更新员工工作经历请求
     */
    void updateWorkExperience(@Valid HrmEmployeeWorkExperienceSaveReqVO reqVO);

    /**
     * 删除员工工作经历
     *
     * @param id 工作经历 Id
     */
    void deleteWorkExperience(Long id);

    /**
     * 校验员工工作经历是否存在
     *
     * @param id 工作经历 Id
     * @return 工作经历
     */
    HrmEmployeeWorkExperienceDO validateWorkExperienceExists(Long id);

    /**
     * 获取员工工作经历列表
     *
     * @param employeeId 员工 Id
     * @return 员工工作经历列表
     */
    List<HrmEmployeeWorkExperienceDO> getWorkExperienceListByEmployeeId(Long employeeId);
}
