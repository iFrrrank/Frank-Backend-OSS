package com.frank.cloud.module.member.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.member.entity.MemberExperienceRecordDO;
import com.frank.cloud.module.member.entity.vo.MemberExperienceRecordPageReqVO;

import javax.validation.Valid;

public interface MemberExperienceRecordService {

    /**
     * 获取会员经验记录
     *
     * @param id 经验记录 Id
     * @return 会员经验记录
     */
    MemberExperienceRecordDO getExperienceRecord(Long id);

    /**
     * 获取会员经验记录分页列表
     *
     * @param pageVO 会员经验记录分页请求
     * @return 会员经验记录分页列表
     */
    PageResult<MemberExperienceRecordDO> getExperienceRecordPage(@Valid MemberExperienceRecordPageReqVO pageVO);
}
