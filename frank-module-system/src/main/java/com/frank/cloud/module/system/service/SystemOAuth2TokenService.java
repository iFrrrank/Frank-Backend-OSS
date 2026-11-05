package com.frank.cloud.module.system.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.system.entity.SystemOAuth2AccessTokenDO;
import com.frank.cloud.module.system.entity.vo.SystemOAuth2AccessTokenPageReqVO;

import java.util.List;

public interface SystemOAuth2TokenService {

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
    SystemOAuth2AccessTokenDO createAccessToken(Long userId, Integer userType, String clientId, List<String> scopes);

    /**
     * 删除访问令牌
     * 注意：该流程中，会移除相关的刷新令牌
     * 参考 DefaultTokenServices 的 revokeToken 方法
     *
     * @param accessToken 刷新令牌
     * @return 访问令牌信息
     */
    SystemOAuth2AccessTokenDO removeAccessToken(String accessToken);

    /**
     * 删除用户的访问令牌
     *
     * @param userId   用户 Id
     * @param userType 用户类型
     */
    void removeAccessToken(Long userId, Integer userType);

    /**
     * 刷新访问令牌
     * 参考 DefaultTokenServices 的 refreshAccessToken 方法
     *
     * @param refreshToken 刷新令牌
     * @param clientId     客户端 Id
     * @return 访问令牌信息
     */
    SystemOAuth2AccessTokenDO refreshAccessToken(String refreshToken, String clientId);

    /**
     * 获取访问令牌
     * 参考 DefaultTokenServices 的 getAccessToken 方法
     *
     * @param accessToken 访问令牌
     * @return 访问令牌信息
     */
    SystemOAuth2AccessTokenDO getAccessToken(String accessToken);

    /**
     * 校验访问令牌
     *
     * @param accessToken 访问令牌
     * @return 访问令牌信息
     */
    SystemOAuth2AccessTokenDO checkAccessToken(String accessToken);

    /**
     * 获取访问令牌分页列表
     *
     * @param reqVO 分页请求
     * @return 访问令牌分页列表
     */
    PageResult<SystemOAuth2AccessTokenDO> getAccessTokenPage(SystemOAuth2AccessTokenPageReqVO reqVO);
}
