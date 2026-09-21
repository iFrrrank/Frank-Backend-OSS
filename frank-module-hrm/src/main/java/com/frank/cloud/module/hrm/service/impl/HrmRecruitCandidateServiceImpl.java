package com.frank.cloud.module.hrm.service.impl;

import cn.hutool.core.util.ObjUtil;
import com.frank.cloud.module.enums.HrmRecruitCandidateStatusEnum;
import com.frank.cloud.module.hrm.entity.HrmRecruitCandidateDO;
import com.frank.cloud.module.hrm.mapper.HrmRecruitCandidateMapper;
import com.frank.cloud.module.hrm.service.HrmRecruitCandidateService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

import java.time.LocalDateTime;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.RECRUIT_CANDIDATE_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.RECRUIT_CANDIDATE_STATUS_TRANSITION_INVALID;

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

    /**
     * 确认招聘候选人入职
     *
     * @param id        候选人 Id
     * @param entryTime 实际入职时间
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void confirmRecruitCandidateEntry(Long id, LocalDateTime entryTime) {
        // 1. 校验候选人处于待入职状态
        HrmRecruitCandidateDO recruitCandidate = validateRecruitCandidateExistsForUpdate(id);
        if (ObjUtil.notEqual(recruitCandidate.getStatus(), HrmRecruitCandidateStatusEnum.PENDING_ENTRY.getStatus())) {
            throw exception(RECRUIT_CANDIDATE_STATUS_TRANSITION_INVALID, HrmRecruitCandidateStatusEnum.JOINED.getName());
        }

        // 2. 确认候选人已入职
        recruitCandidateMapper.updateById(new HrmRecruitCandidateDO().setId(id)
                .setStatus(HrmRecruitCandidateStatusEnum.JOINED.getStatus()).setEntryTime(entryTime)
                .setStatusUpdateTime(LocalDateTime.now()));
    }

    /**
     * 锁定并校验招聘候选人是否存在
     *
     * @param id 候选人 Id
     * @return 候选人
     */
    @Override
    public HrmRecruitCandidateDO validateRecruitCandidateExistsForUpdate(Long id) {
        HrmRecruitCandidateDO recruitCandidate = recruitCandidateMapper.selectByIdForUpdate(id);
        if (recruitCandidate == null) {
            throw exception(RECRUIT_CANDIDATE_NOT_EXISTS);
        }
        return recruitCandidate;
    }
}
