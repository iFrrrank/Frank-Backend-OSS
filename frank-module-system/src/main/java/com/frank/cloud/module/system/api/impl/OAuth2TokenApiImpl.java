package com.frank.cloud.module.system.api.impl;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.OAuth2TokenApi;
import com.frank.cloud.module.api.dto.OAuth2AccessTokenCheckRespDTO;
import com.frank.cloud.module.system.entity.SystemOAuth2AccessTokenDO;
import com.frank.cloud.module.system.service.SystemOAuth2TokenService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@RestController
@Validated
public class OAuth2TokenApiImpl implements OAuth2TokenApi {

    @Resource
    private SystemOAuth2TokenService oauth2TokenService;

    @Override
    public CommonResult<OAuth2AccessTokenCheckRespDTO> checkAccessToken(String accessToken) {
        SystemOAuth2AccessTokenDO accessTokenDO = oauth2TokenService.checkAccessToken(accessToken);
        return success(BeanUtils.toBean(accessTokenDO, OAuth2AccessTokenCheckRespDTO.class));
    }
}
