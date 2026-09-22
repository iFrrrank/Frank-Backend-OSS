package com.frank.cloud.module.hrm.service;

import com.frank.cloud.module.hrm.entity.HrmEmployeeTrainingExperienceDO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeTrainingExperienceSaveReqVO;

import javax.validation.Valid;
import java.util.List;

public interface HrmEmployeeTrainingExperienceService {

    /**
     * 创建员工培训经历
     *
     * @param reqVO 培训经历信息
     * @return 培训经历 Id
     */
    Long createTrainingExperience(@Valid HrmEmployeeTrainingExperienceSaveReqVO reqVO);

    /**
     * 更新员工培训经历
     *
     * @param reqVO 培训经历信息
     */
    void updateTrainingExperience(@Valid HrmEmployeeTrainingExperienceSaveReqVO reqVO);

    /**
     * 删除员工培训经历
     *
     * @param id 培训经历 Id
     */
    void deleteTrainingExperience(Long id);

    /**
     * 校验员工培训经历是否存在
     *
     * @param id 培训经历 Id
     * @return 培训经历
     */
    HrmEmployeeTrainingExperienceDO validateTrainingExperienceExists(Long id);

    /**
     * 获取员工培训经历列表
     *
     * @param employeeId 员工 Id
     * @return 培训经历列表
     */
    List<HrmEmployeeTrainingExperienceDO> getTrainingExperienceListByEmployeeId(Long employeeId);
}
