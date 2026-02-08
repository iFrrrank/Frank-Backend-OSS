package com.frank.cloud.module.member.service;

import com.frank.cloud.module.member.entity.MemberAddressDO;

import java.util.List;

public interface MemberAddressService {

    /**
     * 获取用户收件地址列表
     *
     * @param userId 用户 Id
     * @return 用户收件地址列表
     */
    List<MemberAddressDO> getAddressList(Long userId);
}
