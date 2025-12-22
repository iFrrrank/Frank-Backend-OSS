package com.frank.cloud.module.system.service;

import com.frank.cloud.module.api.dto.SocialUserBindReqDTO;

import javax.validation.Valid;

public interface SocialUserService {

    /**
     * 绑定社交用户
     *
     * @param reqDTO 绑定信息
     * @return 社交用户 openid
     */
    String bindSocialUser(@Valid SocialUserBindReqDTO reqDTO);
}
