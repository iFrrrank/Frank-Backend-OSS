package com.frank.cloud.module.system.service;

import com.frank.cloud.module.system.entity.OAuth2CodeDO;

public interface OAuth2CodeService {

    /**
     * 使用授权码
     *
     * @param code 授权码
     */
    OAuth2CodeDO consumeAuthorizationCode(String code);
}
