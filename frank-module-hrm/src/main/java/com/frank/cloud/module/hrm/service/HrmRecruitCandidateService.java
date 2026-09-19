package com.frank.cloud.module.hrm.service;

import com.frank.cloud.module.hrm.entity.HrmRecruitCandidateDO;

public interface HrmRecruitCandidateService {

    /**
     * 校验招聘候选人是否存在
     *
     * @param id 候选人 Id
     * @return 招聘候选人
     */
    HrmRecruitCandidateDO validateRecruitCandidateExists(Long id);
}
