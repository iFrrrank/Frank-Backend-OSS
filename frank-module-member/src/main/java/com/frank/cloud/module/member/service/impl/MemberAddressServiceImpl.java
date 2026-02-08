package com.frank.cloud.module.member.service.impl;

import com.frank.cloud.module.member.entity.MemberAddressDO;
import com.frank.cloud.module.member.mapper.MemberAddressMapper;
import com.frank.cloud.module.member.service.MemberAddressService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class MemberAddressServiceImpl implements MemberAddressService {

    @Resource
    private MemberAddressMapper memberAddressMapper;

    /**
     * 获取用户收件地址列表
     *
     * @param userId 用户 Id
     * @return 用户收件地址列表
     */
    @Override
    public List<MemberAddressDO> getAddressList(Long userId) {
        return memberAddressMapper.selectListByUserIdAndDefaulted(userId, null);
    }
}
