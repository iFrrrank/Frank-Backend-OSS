package com.frank.cloud.module.system.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.extra.spring.SpringUtil;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.framework.common.util.string.StrUtils;
import com.frank.cloud.module.system.entity.SystemOAuth2ClientDO;
import com.frank.cloud.module.system.entity.vo.SystemOAuth2ClientPageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemOAuth2ClientSaveReqVO;
import com.frank.cloud.module.system.mapper.SystemOAuth2ClientMapper;
import com.frank.cloud.module.system.service.SystemOAuth2ClientService;
import com.frank.cloud.module.system.utils.RedisKeyConstants;
import com.google.common.annotations.VisibleForTesting;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.OAUTH2_CLIENT_AUTHORIZED_GRANT_TYPE_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.OAUTH2_CLIENT_CLIENT_SECRET_ERROR;
import static com.frank.cloud.module.constants.ErrorCodeConstants.OAUTH2_CLIENT_DISABLE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.OAUTH2_CLIENT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.OAUTH2_CLIENT_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.OAUTH2_CLIENT_REDIRECT_URI_NOT_MATCH;
import static com.frank.cloud.module.constants.ErrorCodeConstants.OAUTH2_CLIENT_SCOPE_OVER;

@Service
public class SystemOAuth2ClientServiceImpl implements SystemOAuth2ClientService {

    @Resource
    private SystemOAuth2ClientMapper oauth2ClientMapper;

    /**
     * 创建 OAuth2 客户端
     *
     * @param createReqVO 创建 OAuth2 客户端请求
     * @return OAuth2 客户端 Id
     */
    @Override
    public Long createOAuth2Client(SystemOAuth2ClientSaveReqVO createReqVO) {
        // 校验 OAuth2 客户端是否已经存在
        validateClientIdExists(null, createReqVO.getClientId());
        // 插入
        SystemOAuth2ClientDO client = BeanUtils.toBean(createReqVO, SystemOAuth2ClientDO.class);
        oauth2ClientMapper.insert(client);
        return client.getId();
    }

    /**
     * 更新 OAuth2 客户端
     *
     * @param updateReqVO 更新 OAuth2 客户端请求
     */
    @Override
    @CacheEvict(cacheNames = RedisKeyConstants.OAUTH_CLIENT, allEntries = true)
    // allEntries 清空所有缓存，因为可能修改到 clientId 字段，不好清理
    public void updateOAuth2Client(SystemOAuth2ClientSaveReqVO updateReqVO) {
        // 校验 OAuth2 客户端是否存在
        validateOAuth2ClientExists(updateReqVO.getId());
        // 校验 Client 未被占用
        validateClientIdExists(updateReqVO.getId(), updateReqVO.getClientId());
        // 更新
        SystemOAuth2ClientDO updateObj = BeanUtils.toBean(updateReqVO, SystemOAuth2ClientDO.class);
        oauth2ClientMapper.updateById(updateObj);
    }

    /**
     * 删除 OAuth2 客户端
     *
     * @param id OAuth2 客户端 Id
     */
    @Override
    @CacheEvict(cacheNames = RedisKeyConstants.OAUTH_CLIENT, allEntries = true)
    // allEntries 清空所有缓存，因为 id 不是直接的缓存 key，不好清理
    public void deleteOAuth2Client(Long id) {
        // 校验 OAuth2 客户端是否存在
        validateOAuth2ClientExists(id);
        // 删除
        oauth2ClientMapper.deleteById(id);
    }

    /**
     * 批量删除 OAuth2 客户端
     *
     * @param ids OAuth2 客户端 Ids
     */
    @Override
    @CacheEvict(cacheNames = RedisKeyConstants.OAUTH_CLIENT, allEntries = true)
    public void deleteOAuth2ClientList(List<Long> ids) {
        // 校验 OAuth2 客户端是否存在
        ids.forEach(this::validateOAuth2ClientExists);
        // 删除
        oauth2ClientMapper.deleteByIds(ids);
    }

    /**
     * 获取 OAuth2 客户端
     *
     * @param id OAuth2 客户端 Id
     * @return OAuth2 客户端
     */
    @Override
    public SystemOAuth2ClientDO getOAuth2Client(Long id) {
        return oauth2ClientMapper.selectById(id);
    }

    /**
     * 获取 OAuth2 客户端分页列表
     *
     * @param pageReqVO 客户端分页请求
     * @return OAuth2 客户端分页列表
     */
    @Override
    public PageResult<SystemOAuth2ClientDO> getOAuth2ClientPage(SystemOAuth2ClientPageReqVO pageReqVO) {
        return oauth2ClientMapper.selectPage(pageReqVO);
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
    @Override
    public SystemOAuth2ClientDO validOAuthClientFromCache(String clientId, String clientSecret, String authorizedGrantType, Collection<String> scopes, String redirectUri) {
        // 校验客户端存在、且开启
        SystemOAuth2ClientDO client = getSelf().getOAuth2ClientFromCache(clientId);
        if (client == null) {
            throw exception(OAUTH2_CLIENT_NOT_EXISTS);
        }
        if (CommonStatusEnum.isDisable(client.getStatus())) {
            throw exception(OAUTH2_CLIENT_DISABLE);
        }
        // 校验客户端密钥
        if (StrUtil.isNotEmpty(clientSecret) && ObjectUtil.notEqual(client.getSecret(), clientSecret)) {
            throw exception(OAUTH2_CLIENT_CLIENT_SECRET_ERROR);
        }
        // 校验授权方式
        if (StrUtil.isNotEmpty(authorizedGrantType) && !CollUtil.contains(client.getAuthorizedGrantTypes(), authorizedGrantType)) {
            throw exception(OAUTH2_CLIENT_AUTHORIZED_GRANT_TYPE_NOT_EXISTS);
        }
        // 校验授权范围
        if (CollUtil.isNotEmpty(scopes) && !CollUtil.containsAll(client.getScopes(), scopes)) {
            throw exception(OAUTH2_CLIENT_SCOPE_OVER);
        }
        // 校验回调地址
        if (StrUtil.isNotEmpty(redirectUri) && !StrUtils.startWithAny(redirectUri, client.getRedirectUris())) {
            throw exception(OAUTH2_CLIENT_REDIRECT_URI_NOT_MATCH, redirectUri);
        }
        return client;
    }

    /**
     * 从缓存中获取 OAuth2 客户端
     *
     * @param clientId 客户端 Id
     * @return OAuth2 客户端
     */
    @Override
    @Cacheable(cacheNames = RedisKeyConstants.OAUTH_CLIENT, key = "#clientId", unless = "#result == null")
    public SystemOAuth2ClientDO getOAuth2ClientFromCache(String clientId) {
        return oauth2ClientMapper.selectByClientId(clientId);
    }

    /**
     * 校验 OAuth2 客户端是否已经存在
     *
     * @param id       OAuth2 客户端 Id
     * @param clientId OAuth2 客户端 Id
     */
    @VisibleForTesting
    void validateClientIdExists(Long id, String clientId) {
        SystemOAuth2ClientDO client = oauth2ClientMapper.selectByClientId(clientId);
        if (client == null) {
            return;
        }
        // 如果 id 为空，说明不用比较是否为相同 id 的客户端
        if (id == null) {
            throw exception(OAUTH2_CLIENT_EXISTS);
        }
        if (!client.getId().equals(id)) {
            throw exception(OAUTH2_CLIENT_EXISTS);
        }
    }

    /**
     * 校验 OAuth2 客户端是否存在
     *
     * @param id OAuth2 客户端 Id
     */
    private void validateOAuth2ClientExists(Long id) {
        if (oauth2ClientMapper.selectById(id) == null) {
            throw exception(OAUTH2_CLIENT_NOT_EXISTS);
        }
    }

    /**
     * 获取自身的代理对象，解决 AOP 生效问题
     *
     * @return 自己
     */
    private SystemOAuth2ClientServiceImpl getSelf() {
        return SpringUtil.getBean(getClass());
    }
}
