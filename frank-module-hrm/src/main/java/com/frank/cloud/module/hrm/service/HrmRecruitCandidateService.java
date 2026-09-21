package com.frank.cloud.module.hrm.service;

import com.frank.cloud.module.hrm.entity.HrmRecruitCandidateDO;

import java.time.LocalDateTime;

public interface HrmRecruitCandidateService {

    /**
     * 校验招聘候选人是否存在
     *
     * @param id 候选人 Id
     * @return 招聘候选人
     */
    HrmRecruitCandidateDO validateRecruitCandidateExists(Long id);

    /**
     * 确认招聘候选人入职
     *
     * @param id        候选人 Id
     * @param entryTime 实际入职时间
     */
    void confirmRecruitCandidateEntry(Long id, LocalDateTime entryTime);

    /**
     * 锁定并校验招聘候选人是否存在
     *
     * @param id 候选人 Id
     * @return 候选人
     */
    HrmRecruitCandidateDO validateRecruitCandidateExistsForUpdate(Long id);
}
