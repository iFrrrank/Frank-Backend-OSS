package com.frank.cloud.module.system.service;

import com.xingyuv.jushauth.model.AuthUser;

public interface SocialClientService {

    /**
     * 请求社交平台，获取授权的用户
     *
     * @param socialType 社交平台类型
     * @param userType   用户类型
     * @param code       授权码
     * @param state      授权状态
     * @return 授权用户
     */
    AuthUser getAuthUser(Integer socialType, Integer userType, String code, String state);
}
