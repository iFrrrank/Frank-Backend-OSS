package com.frank.cloud.module.hrm.service.impl;

import com.frank.cloud.module.hrm.entity.HrmRecruitCandidateDO;
import com.frank.cloud.module.hrm.mapper.HrmRecruitCandidateMapper;
import com.frank.cloud.module.hrm.service.HrmRecruitCandidateService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.RECRUIT_CANDIDATE_NOT_EXISTS;

@Service
@Validated
public class HrmRecruitCandidateServiceImpl implements HrmRecruitCandidateService {

    @Resource
    private HrmRecruitCandidateMapper recruitCandidateMapper;

    /**
     * 校验招聘候选人是否存在
     *
     * @param id 候选人 Id
     * @return 招聘候选人
     */
    @Override
    public HrmRecruitCandidateDO validateRecruitCandidateExists(Long id) {
        HrmRecruitCandidateDO recruitCandidate = recruitCandidateMapper.selectById(id);
        if (recruitCandidate == null) {
            throw exception(RECRUIT_CANDIDATE_NOT_EXISTS);
        }
        return recruitCandidate;
    }
}
