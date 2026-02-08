package com.frank.cloud.module.member.service.impl;

import cn.hutool.core.util.StrUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.enums.MemberExperienceBizTypeEnum;
import com.frank.cloud.module.member.entity.MemberExperienceRecordDO;
import com.frank.cloud.module.member.entity.convert.MemberExperienceRecordConvert;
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
     * 根据业务类型创建经验变动记录
     *
     * @param userId          会员用户 Id
     * @param experience      变动经验值
     * @param totalExperience 会员当前的经验
     * @param bizType         业务类型
     * @param bizId           业务 Id
     */
    @Override
    public void createExperienceRecord(Long userId, Integer experience, Integer totalExperience, MemberExperienceBizTypeEnum bizType, String bizId) {
        String description = StrUtil.format(bizType.getDescription(), experience);
        MemberExperienceRecordDO record = MemberExperienceRecordConvert.INSTANCE.convert(userId, experience, totalExperience, bizId, bizType.getType(), bizType.getTitle(), description);
        experienceLogMapper.insert(record);
    }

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
