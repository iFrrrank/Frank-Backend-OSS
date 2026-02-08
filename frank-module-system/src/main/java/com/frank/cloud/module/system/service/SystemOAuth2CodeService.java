package com.frank.cloud.module.system.service;

import com.frank.cloud.module.system.entity.SystemOAuth2CodeDO;

import java.util.List;

public interface SystemOAuth2CodeService {

    /**
     * 创建授权码
     * 参考 JdbcAuthorizationCodeServices 的 createAuthorizationCode 方法
     *
     * @param userId      用户 Id
     * @param userType    用户类型
     * @param clientId    OAuth2 客户端 Id
     * @param scopes      授权范围
     * @param redirectUri 重定向 URI
     * @param state       状态
     * @return 授权码信息
     */
    SystemOAuth2CodeDO createAuthorizationCode(Long userId, Integer userType, String clientId, List<String> scopes, String redirectUri, String state);

    /**
     * 使用授权码
     *
     * @param code 授权码
     */
    SystemOAuth2CodeDO consumeAuthorizationCode(String code);
}
