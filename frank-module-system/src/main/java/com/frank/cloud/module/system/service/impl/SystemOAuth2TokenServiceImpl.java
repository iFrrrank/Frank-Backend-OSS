package com.frank.cloud.module.system.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.frank.cloud.framework.common.enums.UserTypeEnum;
import com.frank.cloud.framework.common.exception.enums.GlobalErrorCodeConstants;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.date.DateUtils;
import com.frank.cloud.framework.security.core.LoginUser;
import com.frank.cloud.module.system.entity.SystemOAuth2AccessTokenDO;
import com.frank.cloud.module.system.entity.SystemOAuth2ClientDO;
import com.frank.cloud.module.system.entity.SystemOAuth2RefreshTokenDO;
import com.frank.cloud.module.system.entity.SystemUserDO;
import com.frank.cloud.module.system.entity.dao.SystemOAuth2AccessTokenRedisDAO;
import com.frank.cloud.module.system.entity.vo.SystemOAuth2AccessTokenPageReqVO;
import com.frank.cloud.module.system.mapper.SystemOAuth2AccessTokenMapper;
import com.frank.cloud.module.system.mapper.SystemOAuth2RefreshTokenMapper;
import com.frank.cloud.module.system.service.SystemOAuth2ClientService;
import com.frank.cloud.module.system.service.SystemOAuth2TokenService;
import com.frank.cloud.module.system.service.SystemUserService;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception0;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;

@Service
public class SystemOAuth2TokenServiceImpl implements SystemOAuth2TokenService {

    @Resource
    private SystemOAuth2ClientService oauth2ClientService;

    @Resource
    private SystemOAuth2RefreshTokenMapper oauth2RefreshTokenMapper;

    @Resource
    private SystemOAuth2AccessTokenMapper oauth2AccessTokenMapper;

    @Resource
    private SystemOAuth2AccessTokenRedisDAO oauth2AccessTokenRedisDAO;

    @Resource
    @Lazy // 懒加载，避免循环依赖
    private SystemUserService userService;

    /**
     * 生成刷新令牌
     *
     * @return 刷新令牌
     */
    private static String generateRefreshToken() {
        return IdUtil.fastSimpleUUID();
    }

    /**
     * 生成访问令牌
     *
     * @return 访问令牌
     */
    private static String generateAccessToken() {
        return IdUtil.fastSimpleUUID();
    }

    /**
     * 创建访问令牌
     * 注意：该流程中，会包含创建刷新令牌的创建
     * 参考 DefaultTokenServices 的 createAccessToken 方法
     *
     * @param userId   用户 Id
     * @param userType 用户类型
     * @param clientId 客户端 Id
     * @param scopes   授权范围
     * @return 访问令牌的信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public SystemOAuth2AccessTokenDO createAccessToken(Long userId, Integer userType, String clientId, List<String> scopes) {
        SystemOAuth2ClientDO clientDO = oauth2ClientService.validOAuthClientFromCache(clientId);
        // 创建刷新令牌
        SystemOAuth2RefreshTokenDO refreshTokenDO = createOAuth2RefreshToken(userId, userType, clientDO, scopes);
        // 创建访问令牌
        return createOAuth2AccessToken(refreshTokenDO, clientDO);
    }

    /**
     * 删除访问令牌
     * 注意：该流程中，会移除相关的刷新令牌
     * 参考 DefaultTokenServices 的 revokeToken 方法
     *
     * @param accessToken 刷新令牌
     * @return 访问令牌信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public SystemOAuth2AccessTokenDO removeAccessToken(String accessToken) {
        // 删除访问令牌
        SystemOAuth2AccessTokenDO accessTokenDO = oauth2AccessTokenMapper.selectByAccessToken(accessToken);
        if (accessTokenDO == null) {
            return null;
        }
        oauth2AccessTokenMapper.deleteById(accessTokenDO.getId());
        oauth2AccessTokenRedisDAO.delete(accessToken);
        // 删除刷新令牌
        oauth2RefreshTokenMapper.deleteByRefreshToken(accessTokenDO.getRefreshToken());
        oauth2AccessTokenRedisDAO.delete(accessTokenDO.getRefreshToken());
        return accessTokenDO;
    }

    /**
     * 删除用户的访问令牌
     *
     * @param userId   用户 Id
     * @param userType 用户类型
     */
    @Override
    public void removeAccessToken(Long userId, Integer userType) {
        List<SystemOAuth2AccessTokenDO> accessTokens = oauth2AccessTokenMapper.selectListByUserIdAndUserType(userId, userType);
        if (CollUtil.isEmpty(accessTokens)) {
            return;
        }
        accessTokens.forEach(accessToken -> {
            // 删除访问令牌
            oauth2AccessTokenMapper.deleteById(accessToken.getId());
            oauth2AccessTokenRedisDAO.delete(accessToken.getAccessToken());
            // 删除刷新令牌
            oauth2RefreshTokenMapper.deleteByRefreshToken(accessToken.getRefreshToken());
            oauth2AccessTokenRedisDAO.delete(accessToken.getRefreshToken());
        });
    }

    /**
     * 获取访问令牌
     * 参考 DefaultTokenServices 的 getAccessToken 方法
     *
     * @param accessToken 访问令牌
     * @return 访问令牌信息
     */
    @Override
    public SystemOAuth2AccessTokenDO getAccessToken(String accessToken) {
        // 优先从 Redis 中获取
        SystemOAuth2AccessTokenDO accessTokenDO = oauth2AccessTokenRedisDAO.get(accessToken);
        if (accessTokenDO != null) {
            return accessTokenDO;
        }
        // 获取不到，从 MySQL 中获取
        accessTokenDO = oauth2AccessTokenMapper.selectByAccessToken(accessToken);
        // 如果在 MySQL 存在，则往 Redis 中写入
        if (accessTokenDO != null && !DateUtils.isExpired(accessTokenDO.getExpiresTime())) {
            oauth2AccessTokenRedisDAO.set(accessTokenDO);
        }
        return accessTokenDO;
    }

    /**
     * 校验访问令牌
     *
     * @param accessToken 访问令牌
     * @return 访问令牌信息
     */
    @Override
    public SystemOAuth2AccessTokenDO checkAccessToken(String accessToken) {
        SystemOAuth2AccessTokenDO accessTokenDO = getAccessToken(accessToken);
        if (accessTokenDO == null) {
            throw exception0(GlobalErrorCodeConstants.UNAUTHORIZED.getCode(), "访问令牌不存在");
        }
        if (DateUtils.isExpired(accessTokenDO.getExpiresTime())) {
            throw exception0(GlobalErrorCodeConstants.UNAUTHORIZED.getCode(), "访问令牌已过期");
        }
        return accessTokenDO;
    }

    /**
     * 创建访问令牌
     *
     * @param refreshTokenDO 刷新令牌
     * @param clientDO       客户端
     * @return 访问令牌
     */
    private SystemOAuth2AccessTokenDO createOAuth2AccessToken(SystemOAuth2RefreshTokenDO refreshTokenDO, SystemOAuth2ClientDO clientDO) {
        SystemOAuth2AccessTokenDO accessTokenDO = new SystemOAuth2AccessTokenDO().setAccessToken(generateAccessToken())
                .setUserId(refreshTokenDO.getUserId()).setUserType(refreshTokenDO.getUserType())
                .setUserInfo(buildUserInfo(refreshTokenDO.getUserId(), refreshTokenDO.getUserType()))
                .setClientId(clientDO.getClientId()).setScopes(refreshTokenDO.getScopes())
                .setRefreshToken(refreshTokenDO.getRefreshToken())
                .setExpiresTime(LocalDateTime.now().plusSeconds(clientDO.getAccessTokenValiditySeconds()));
        oauth2AccessTokenMapper.insert(accessTokenDO);
        // 记录到 Redis 中
        oauth2AccessTokenRedisDAO.set(accessTokenDO);
        return accessTokenDO;
    }

    /**
     * 刷新访问令牌
     * 参考 DefaultTokenServices 的 refreshAccessToken 方法
     *
     * @param refreshToken 刷新令牌
     * @param clientId     客户端 Id
     * @return 访问令牌信息
     */
    @Override
    public SystemOAuth2AccessTokenDO refreshAccessToken(String refreshToken, String clientId) {
        // 查询访问令牌
        SystemOAuth2RefreshTokenDO refreshTokenDO = oauth2RefreshTokenMapper.selectByRefreshToken(refreshToken);
        if (refreshTokenDO == null) {
            throw exception0(GlobalErrorCodeConstants.BAD_REQUEST.getCode(), "无效的刷新令牌");
        }

        // 校验 Client 匹配
        SystemOAuth2ClientDO clientDO = oauth2ClientService.validOAuthClientFromCache(clientId);
        if (ObjectUtil.notEqual(clientId, refreshTokenDO.getClientId())) {
            throw exception0(GlobalErrorCodeConstants.BAD_REQUEST.getCode(), "刷新令牌的客户端编号不正确");
        }

        // 移除相关的访问令牌
        List<SystemOAuth2AccessTokenDO> accessTokenDOs = oauth2AccessTokenMapper.selectListByRefreshToken(refreshToken);
        if (CollUtil.isNotEmpty(accessTokenDOs)) {
            oauth2AccessTokenMapper.deleteByIds(convertSet(accessTokenDOs, SystemOAuth2AccessTokenDO::getId));
            oauth2AccessTokenRedisDAO.deleteList(convertSet(accessTokenDOs, SystemOAuth2AccessTokenDO::getAccessToken));
        }

        // 已过期的情况下，删除刷新令牌
        if (DateUtils.isExpired(refreshTokenDO.getExpiresTime())) {
            oauth2RefreshTokenMapper.deleteById(refreshTokenDO.getId());
            throw exception0(GlobalErrorCodeConstants.UNAUTHORIZED.getCode(), "刷新令牌已过期");
        }

        // 创建访问令牌
        return createOAuth2AccessToken(refreshTokenDO, clientDO);
    }

    /**
     * 获取访问令牌分页列表
     *
     * @param reqVO 分页请求
     * @return 访问令牌分页列表
     */
    @Override
    public PageResult<SystemOAuth2AccessTokenDO> getAccessTokenPage(SystemOAuth2AccessTokenPageReqVO reqVO) {
        return oauth2AccessTokenMapper.selectPage(reqVO);
    }

    /**
     * 加载用户信息，方便 {@link com.frank.cloud.framework.security.core.LoginUser} 获取到昵称、部门等信息
     *
     * @param userId   用户 Id
     * @param userType 用户类型
     * @return 用户信息
     */
    private Map<String, String> buildUserInfo(Long userId, Integer userType) {
        if (userId == null || userId <= 0) {
            return Collections.emptyMap();
        }
        if (userType.equals(UserTypeEnum.ADMIN.getValue())) {
            SystemUserDO user = userService.getUser(userId);
            return MapUtil.builder(LoginUser.INFO_KEY_NICKNAME, user.getNickname()).put(LoginUser.INFO_KEY_DEPT_ID, StrUtil.toStringOrNull(user.getDeptId())).build();
        } else if (userType.equals(UserTypeEnum.MEMBER.getValue())) {
            // 注意：目前 Member 暂时不读取，可以按需实现
            return Collections.emptyMap();
        }
        return null;
    }

    /**
     * 创建刷新令牌
     *
     * @param userId   用户 Id
     * @param userType 用户类型
     * @param clientDO 客户端
     * @param scopes   授权范围
     * @return 刷新令牌
     */
    private SystemOAuth2RefreshTokenDO createOAuth2RefreshToken(Long userId, Integer userType, SystemOAuth2ClientDO clientDO, List<String> scopes) {
        SystemOAuth2RefreshTokenDO refreshToken = new SystemOAuth2RefreshTokenDO().setRefreshToken(generateRefreshToken())
                .setUserId(userId).setUserType(userType).setClientId(clientDO.getClientId()).setScopes(scopes)
                .setExpiresTime(LocalDateTime.now().plusSeconds(clientDO.getRefreshTokenValiditySeconds()));
        oauth2RefreshTokenMapper.insert(refreshToken);
        return refreshToken;
    }
}
