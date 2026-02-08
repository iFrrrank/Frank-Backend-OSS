package com.frank.cloud.module.member.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.enums.MemberExperienceBizTypeEnum;
import com.frank.cloud.module.member.entity.MemberExperienceRecordDO;
import com.frank.cloud.module.member.entity.vo.MemberExperienceRecordPageReqVO;

import javax.validation.Valid;

public interface MemberExperienceRecordService {

    /**
     * 根据业务类型创建经验变动记录
     *
     * @param userId          会员用户 Id
     * @param experience      变动经验值
     * @param totalExperience 会员当前的经验
     * @param bizType         业务类型
     * @param bizId           业务 Id
     */
    void createExperienceRecord(Long userId, Integer experience, Integer totalExperience, MemberExperienceBizTypeEnum bizType, String bizId);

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
