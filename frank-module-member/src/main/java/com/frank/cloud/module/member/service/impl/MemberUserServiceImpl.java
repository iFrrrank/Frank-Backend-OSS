package com.frank.cloud.module.member.service.impl;

import com.frank.cloud.module.api.SmsCodeApi;
import com.frank.cloud.module.api.SocialClientApi;
import com.frank.cloud.module.member.mapper.MemberUserMapper;
import com.frank.cloud.module.member.service.MemberUserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class MemberUserServiceImpl implements MemberUserService {

    @Resource
    private MemberUserMapper memberUserMapper;

    @Resource
    private SmsCodeApi smsCodeApi;

    @Resource
    private SocialClientApi socialClientApi;

    @Resource
    private PasswordEncoder passwordEncoder;

    /**
     * 获取指定用户分组下的用户数量
     *
     * @param groupId 用户分组 Id
     * @return 用户数量
     */
    @Override
    public Long getUserCountByGroupId(Long groupId) {
        return memberUserMapper.selectCountByGroupId(groupId);
    }

    /**
     * 获取指定用户等级下的用户数量
     *
     * @param levelId 用户等级 Id
     * @return 用户数量
     */
    @Override
    public Long getUserCountByLevelId(Long levelId) {
        return memberUserMapper.selectCountByLevelId(levelId);
    }
}
