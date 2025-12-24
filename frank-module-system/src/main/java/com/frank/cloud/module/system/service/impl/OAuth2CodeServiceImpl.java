package com.frank.cloud.module.system.service.impl;

import com.frank.cloud.framework.common.util.date.DateUtils;
import com.frank.cloud.module.system.entity.OAuth2CodeDO;
import com.frank.cloud.module.system.mapper.OAuth2CodeMapper;
import com.frank.cloud.module.system.service.OAuth2CodeService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.OAUTH2_CODE_EXPIRE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.OAUTH2_CODE_NOT_EXISTS;

@Service
@Validated
public class OAuth2CodeServiceImpl implements OAuth2CodeService {

    @Resource
    private OAuth2CodeMapper oauth2CodeMapper;

    /**
     * 使用授权码
     *
     * @param code 授权码
     */
    @Override
    public OAuth2CodeDO consumeAuthorizationCode(String code) {
        OAuth2CodeDO codeDO = oauth2CodeMapper.selectByCode(code);
        if (codeDO == null) {
            throw exception(OAUTH2_CODE_NOT_EXISTS);
        }
        if (DateUtils.isExpired(codeDO.getExpiresTime())) {
            throw exception(OAUTH2_CODE_EXPIRE);
        }
        oauth2CodeMapper.deleteById(codeDO.getId());
        return codeDO;
    }
}
