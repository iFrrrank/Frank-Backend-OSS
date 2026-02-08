package com.frank.cloud.module.member.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.member.entity.MemberExperienceRecordDO;
import com.frank.cloud.module.member.entity.vo.MemberExperienceRecordPageReqVO;
import com.frank.cloud.module.member.mapper.MemberExperienceRecordMapper;
import com.frank.cloud.module.member.service.MemberExperienceRecordService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class MemberExperienceRecordServiceImpl implements MemberExperienceRecordService {

    @Resource
    private MemberExperienceRecordMapper experienceLogMapper;

    /**
     * 获取会员经验记录
     *
     * @param id 经验记录 Id
     * @return 会员经验记录
     */
    @Override
    public MemberExperienceRecordDO getExperienceRecord(Long id) {
        return experienceLogMapper.selectById(id);
    }

    /**
     * 获取会员经验记录分页列表
     *
     * @param pageVO 会员经验记录分页请求
     * @return 会员经验记录分页列表
     */
    @Override
    public PageResult<MemberExperienceRecordDO> getExperienceRecordPage(MemberExperienceRecordPageReqVO pageVO) {
        return experienceLogMapper.selectPage(pageVO);
    }
}
