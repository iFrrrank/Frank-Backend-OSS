package com.frank.cloud.module.system.service.impl;

import cn.hutool.core.util.IdUtil;
import com.frank.cloud.framework.common.util.date.DateUtils;
import com.frank.cloud.module.system.entity.SystemOAuth2CodeDO;
import com.frank.cloud.module.system.mapper.SystemOAuth2CodeMapper;
import com.frank.cloud.module.system.service.SystemOAuth2CodeService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.OAUTH2_CODE_EXPIRE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.OAUTH2_CODE_NOT_EXISTS;

@Service
@Validated
public class SystemOAuth2CodeServiceImpl implements SystemOAuth2CodeService {

    /**
     * 授权码的过期时间，默认 5 分钟
     */
    private static final Integer TIMEOUT = 5 * 60;

    @Resource
    private SystemOAuth2CodeMapper oauth2CodeMapper;

    /**
     * 生成授权码
     *
     * @return 授权码
     */
    private static String generateCode() {
        return IdUtil.fastSimpleUUID();
    }

    /**
     * 使用授权码
     *
     * @param code 授权码
     */
    @Override
    public SystemOAuth2CodeDO consumeAuthorizationCode(String code) {
        SystemOAuth2CodeDO codeDO = oauth2CodeMapper.selectByCode(code);
        if (codeDO == null) {
            throw exception(OAUTH2_CODE_NOT_EXISTS);
        }
        if (DateUtils.isExpired(codeDO.getExpiresTime())) {
            throw exception(OAUTH2_CODE_EXPIRE);
        }
        oauth2CodeMapper.deleteById(codeDO.getId());
        return codeDO;
    }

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
    @Override
    public SystemOAuth2CodeDO createAuthorizationCode(Long userId, Integer userType, String clientId, List<String> scopes, String redirectUri, String state) {
        SystemOAuth2CodeDO codeDO = new SystemOAuth2CodeDO().setCode(generateCode())
                .setUserId(userId).setUserType(userType)
                .setClientId(clientId).setScopes(scopes)
                .setExpiresTime(LocalDateTime.now().plusSeconds(TIMEOUT))
                .setRedirectUri(redirectUri).setState(state);
        oauth2CodeMapper.insert(codeDO);
        return codeDO;
    }
}
