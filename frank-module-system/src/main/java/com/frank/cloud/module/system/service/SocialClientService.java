package com.frank.cloud.module.system.service;

import com.frank.cloud.module.enums.SocialTypeEnum;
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

    /**
     * 获取社交平台的授权 URL
     *
     * @param socialType  社交平台的类型 {@link SocialTypeEnum}
     * @param userType    用户类型
     * @param redirectUri 重定向 URL
     * @return 社交平台的授权 URL
     */
    String getAuthorizeUrl(Integer socialType, Integer userType, String redirectUri);
}
