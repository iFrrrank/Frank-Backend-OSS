package com.frank.cloud.module.system.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.system.entity.OAuth2ClientDO;
import com.frank.cloud.module.system.entity.vo.OAuth2ClientPageReqVO;
import com.frank.cloud.module.system.entity.vo.OAuth2ClientSaveReqVO;

import javax.validation.Valid;
import java.util.Collection;

public interface OAuth2ClientService {

    /**
     * 创建 OAuth2 客户端
     *
     * @param createReqVO 创建 OAuth2 客户端请求
     * @return OAuth2 客户端 Id
     */
    Long createOAuth2Client(@Valid OAuth2ClientSaveReqVO createReqVO);

    /**
     * 更新 OAuth2 客户端
     *
     * @param updateReqVO 更新 OAuth2 客户端请求
     */
    void updateOAuth2Client(OAuth2ClientSaveReqVO updateReqVO);

    /**
     * 删除 OAuth2 客户端
     *
     * @param id OAuth2 客户端 Id
     */
    void deleteOAuth2Client(Long id);

    /**
     * 获取 OAuth2 客户端
     *
     * @param id OAuth2 客户端 Id
     * @return OAuth2 客户端
     */
    OAuth2ClientDO getOAuth2Client(Long id);

    /**
     * 获取 OAuth2 客户端分页列表
     *
     * @param pageReqVO 分页请求
     * @return OAuth2 客户端分页列表
     */
    PageResult<OAuth2ClientDO> getOAuth2ClientPage(OAuth2ClientPageReqVO pageReqVO);

    /**
     * 从缓存中，校验客户端是否合法
     *
     * @return 客户端
     */
    default OAuth2ClientDO validOAuthClientFromCache(String clientId) {
        return validOAuthClientFromCache(clientId, null, null, null, null);
    }

    /**
     * 从缓存中，校验客户端是否合法
     * 非空时，进行校验
     *
     * @param clientId            客户端 Id
     * @param clientSecret        客户端密钥
     * @param authorizedGrantType 授权方式
     * @param scopes              授权范围
     * @param redirectUri         重定向地址
     * @return 客户端
     */
    OAuth2ClientDO validOAuthClientFromCache(String clientId, String clientSecret, String authorizedGrantType, Collection<String> scopes, String redirectUri);

    /**
     * 从缓存中获取 OAuth2 客户端
     *
     * @param clientId 客户端 Id
     * @return OAuth2 客户端
     */
    OAuth2ClientDO getOAuth2ClientFromCache(String clientId);
}
