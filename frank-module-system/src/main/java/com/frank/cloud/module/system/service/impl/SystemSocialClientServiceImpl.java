package com.frank.cloud.module.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.ReflectUtil;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.http.HttpUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.enums.SocialTypeEnum;
import com.frank.cloud.module.system.entity.SystemSocialClientDO;
import com.frank.cloud.module.system.entity.vo.SystemSocialClientPageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemSocialClientSaveReqVO;
import com.frank.cloud.module.system.mapper.SystemSocialClientMapper;
import com.frank.cloud.module.system.service.SystemSocialClientService;
import com.google.common.annotations.VisibleForTesting;
import com.xingyuv.jushauth.config.AuthConfig;
import com.xingyuv.jushauth.model.AuthCallback;
import com.xingyuv.jushauth.model.AuthResponse;
import com.xingyuv.jushauth.model.AuthUser;
import com.xingyuv.jushauth.request.AuthRequest;
import com.xingyuv.jushauth.utils.AuthStateUtils;
import com.xingyuv.justauth.AuthRequestFactory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Objects;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.json.JsonUtils.toJsonString;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SOCIAL_CLIENT_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SOCIAL_CLIENT_UNIQUE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SOCIAL_USER_AUTH_FAILURE;

@Service
@Slf4j
public class SystemSocialClientServiceImpl implements SystemSocialClientService {

    @Resource
    private AuthRequestFactory authRequestFactory;

    @Resource
    private SystemSocialClientMapper socialClientMapper;

    /**
     * 创建社交客户端
     *
     * @param createReqVO 创建社交客户端请求
     * @return 社交客户端 Id
     */
    @Override
    public Long createSocialClient(SystemSocialClientSaveReqVO createReqVO) {
        // 校验社交客户端是否重复
        validateSocialClientUnique(null, createReqVO.getUserType(), createReqVO.getSocialType());
        // 插入
        SystemSocialClientDO client = BeanUtils.toBean(createReqVO, SystemSocialClientDO.class);
        socialClientMapper.insert(client);
        return client.getId();
    }

    /**
     * 更新社交客户端
     *
     * @param updateReqVO 更新社交客户端请求
     */
    @Override
    public void updateSocialClient(SystemSocialClientSaveReqVO updateReqVO) {
        // 校验社交客户端是否存在
        validateSocialClientExists(updateReqVO.getId());
        // 校验重复
        validateSocialClientUnique(updateReqVO.getId(), updateReqVO.getUserType(), updateReqVO.getSocialType());

        // 更新
        SystemSocialClientDO updateObj = BeanUtils.toBean(updateReqVO, SystemSocialClientDO.class);
        socialClientMapper.updateById(updateObj);
    }

    /**
     * 删除社交客户端
     *
     * @param id 社交客户端 Id
     */
    @Override
    public void deleteSocialClient(Long id) {
        // 校验存在
        validateSocialClientExists(id);
        // 删除
        socialClientMapper.deleteById(id);
    }

    /**
     * 获取社交客户端
     *
     * @param id 社交客户端 Id
     * @return 社交客户端
     */
    @Override
    public SystemSocialClientDO getSocialClient(Long id) {
        return socialClientMapper.selectById(id);
    }

    /**
     * 获取社交客户端分页列表
     *
     * @param pageReqVO 分页请求
     * @return 社交客户端分页列表
     */
    @Override
    public PageResult<SystemSocialClientDO> getSocialClientPage(SystemSocialClientPageReqVO pageReqVO) {
        return socialClientMapper.selectPage(pageReqVO);
    }

    /**
     * 请求社交平台，获取授权的用户
     *
     * @param socialType 社交平台类型
     * @param userType   用户类型
     * @param code       授权码
     * @param state      授权状态
     * @return 授权用户
     */
    @Override
    public AuthUser getAuthUser(Integer socialType, Integer userType, String code, String state) {
        // 构建请求
        AuthRequest authRequest = buildAuthRequest(socialType, userType);
        AuthCallback authCallback = AuthCallback.builder().code(code).state(state).build();
        // 执行请求
        AuthResponse<?> authResponse = authRequest.login(authCallback);
        log.info("[getAuthUser][请求社交平台 type({}) request({}) response({})]", socialType, toJsonString(authCallback), toJsonString(authResponse));
        if (!authResponse.ok()) {
            throw exception(SOCIAL_USER_AUTH_FAILURE, authResponse.getMsg());
        }
        return (AuthUser) authResponse.getData();
    }

    /**
     * 获取社交平台的授权 URL
     *
     * @param socialType  社交平台的类型 {@link SocialTypeEnum}
     * @param userType    用户类型
     * @param redirectUri 重定向 URL
     * @return 社交平台的授权 URL
     */
    @Override
    public String getAuthorizeUrl(Integer socialType, Integer userType, String redirectUri) {
        // 获取对应的 AuthRequest 实现
        AuthRequest authRequest = buildAuthRequest(socialType, userType);
        // 生成跳转地址
        String authorizeUri = authRequest.authorize(AuthStateUtils.createState());
        return HttpUtils.replaceUrlQuery(authorizeUri, "redirect_uri", redirectUri);
    }

    /**
     * 校验社交应用是否重复，需要保证 userType + socialType 唯一
     * 原因是，不同端（userType）选择某个社交登录（socialType）时，需要通过 {@link #buildAuthRequest(Integer, Integer)} 构建对应的请求
     *
     * @param id         Id
     * @param userType   用户类型
     * @param socialType 社交类型
     */
    private void validateSocialClientUnique(Long id, Integer userType, Integer socialType) {
        SystemSocialClientDO client = socialClientMapper.selectBySocialTypeAndUserType(
                socialType, userType);
        if (client == null) {
            return;
        }
        // 新增时，说明重复
        if (id == null || ObjUtil.notEqual(id, client.getId())) { // 更新时，如果 id 不一致，说明重复
            throw exception(SOCIAL_CLIENT_UNIQUE);
        }
    }

    /**
     * 校验社交客户端是否存在
     *
     * @param id 社交客户端 Id
     */
    private void validateSocialClientExists(Long id) {
        if (socialClientMapper.selectById(id) == null) {
            throw exception(SOCIAL_CLIENT_NOT_EXISTS);
        }
    }

    /**
     * 构建 AuthRequest 对象
     *
     * @param socialType 社交类型
     * @param userType   用户类型
     * @return AuthRequest 对象
     */
    @VisibleForTesting
    AuthRequest buildAuthRequest(Integer socialType, Integer userType) {
        // 1. 先查找默认的配置项，从 application-*.yaml 中读取
        AuthRequest request = authRequestFactory.get(SocialTypeEnum.valueOfType(socialType).getSource());
        Assert.notNull(request, String.format("社交平台(%d)不存在", socialType));
        // 2. 查询 DB 的配置项，如果存在则进行覆盖
        SystemSocialClientDO client = socialClientMapper.selectBySocialTypeAndUserType(socialType, userType);
        if (client != null && Objects.equals(client.getStatus(), CommonStatusEnum.ENABLE.getStatus())) {
            // 2.1 构造新的 AuthConfig 对象
            AuthConfig authConfig = (AuthConfig) ReflectUtil.getFieldValue(request, "config");
            AuthConfig newAuthConfig = ReflectUtil.newInstance(authConfig.getClass());
            BeanUtil.copyProperties(authConfig, newAuthConfig);
            // 2.2 修改对应的 clientId + clientSecret 密钥
            newAuthConfig.setClientId(client.getClientId());
            newAuthConfig.setClientSecret(client.getClientSecret());
            if (client.getAgentId() != null) { // 如果有 agentId 则修改 agentId
                newAuthConfig.setAgentId(client.getAgentId());
            }
            // 2.3 设置 request 里，进行后续使用
            ReflectUtil.setFieldValue(request, "config", newAuthConfig);
        }
        return request;
    }
}
