package com.frank.cloud.module.system.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.Assert;
import com.frank.cloud.framework.common.util.date.DateUtils;
import com.frank.cloud.module.system.entity.SystemOAuth2ApproveDO;
import com.frank.cloud.module.system.entity.SystemOAuth2ClientDO;
import com.frank.cloud.module.system.mapper.SystemOAuth2ApproveMapper;
import com.frank.cloud.module.system.service.SystemOAuth2ApproveService;
import com.frank.cloud.module.system.service.SystemOAuth2ClientService;
import com.google.common.annotations.VisibleForTesting;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;

@Service
@Validated
public class SystemOAuth2ApproveServiceImpl implements SystemOAuth2ApproveService {

    /**
     * 批准的过期时间，默认 30 天
     * 单位：秒
     */
    private static final Integer TIMEOUT = 30 * 24 * 60 * 60;

    @Resource
    private SystemOAuth2ApproveMapper oauth2ApproveMapper;

    @Resource
    private SystemOAuth2ClientService oauth2ClientService;

    /**
     * 获取用户已经授权的信息，排除已过期的
     *
     * @param userId   用户 Id
     * @param userType 用户类型
     * @param clientId OAuth2 客户端 Id
     * @return 授权是否通过
     */
    @Override
    public List<SystemOAuth2ApproveDO> getApproveList(Long userId, Integer userType, String clientId) {
        List<SystemOAuth2ApproveDO> approveDOs = oauth2ApproveMapper.selectListByUserIdAndUserTypeAndClientId(userId, userType, clientId);
        approveDOs.removeIf(o -> DateUtils.isExpired(o.getExpiresTime()));
        return approveDOs;
    }

    /**
     * 判断用户对客户端的授权是否通过
     * 参考 ApprovalStoreUserApprovalHandler 的 checkForPreApproval 方法
     *
     * @param userId          用户 Id
     * @param userType        用户类型
     * @param clientId        OAuth2 客户端 Id
     * @param requestedScopes 授权范围
     * @return 授权是否通过
     */
    @Override
    @Transactional
    public boolean checkForPreApproval(Long userId, Integer userType, String clientId, Collection<String> requestedScopes) {
        // 第一步，基于 Client 的自动授权计算，如果 scopes 都在自动授权中，则返回 true 通过
        SystemOAuth2ClientDO clientDO = oauth2ClientService.validOAuthClientFromCache(clientId);
        Assert.notNull(clientDO, "客户端不能为空");
        if (CollUtil.containsAll(clientDO.getAutoApproveScopes(), requestedScopes)) {
            LocalDateTime expireTime = LocalDateTime.now().plusSeconds(TIMEOUT);
            for (String scope : requestedScopes) {
                saveApprove(userId, userType, clientId, scope, true, expireTime);
            }
            return true;
        }

        // 第二步，算上用户已经批准的授权。如果 scopes 都包含，则返回 true
        List<SystemOAuth2ApproveDO> approveDOs = getApproveList(userId, userType, clientId);
        Set<String> scopes = convertSet(approveDOs, SystemOAuth2ApproveDO::getScope, SystemOAuth2ApproveDO::getApproved); // 只保留未过期的 + 同意的
        return CollUtil.containsAll(scopes, requestedScopes);
    }

    /**
     * 用户基于 scopes 的选项申请授权时，计算最终是否通过
     *
     * @param userId          用户 Id
     * @param userType        用户类型
     * @param clientId        OAuth2 客户端 Id
     * @param requestedScopes 授权范围
     * @return 授权是否通过
     */
    @Override
    @Transactional
    public boolean updateAfterApproval(Long userId, Integer userType, String clientId, Map<String, Boolean> requestedScopes) {
        // 如果 requestedScopes 为空，说明没有要求，则返回 true 通过
        if (CollUtil.isEmpty(requestedScopes)) {
            return true;
        }
        // 更新批准的信息
        boolean success = false; // 需要至少有一个同意
        LocalDateTime expireTime = LocalDateTime.now().plusSeconds(TIMEOUT);
        for (Map.Entry<String, Boolean> entry : requestedScopes.entrySet()) {
            if (entry.getValue()) {
                success = true;
            }
            saveApprove(userId, userType, clientId, entry.getKey(), entry.getValue(), expireTime);
        }
        return success;
    }

    /**
     * 保存授权列表
     *
     * @param userId     用户 Id
     * @param userType   用户类型
     * @param clientId   OAuth2 客户端 Id
     * @param scope      授权范围
     * @param approved   是否接口
     * @param expireTime 超时时间
     */
    @VisibleForTesting
    private void saveApprove(Long userId, Integer userType, String clientId, String scope, Boolean approved, LocalDateTime expireTime) {
        // 先更新
        SystemOAuth2ApproveDO approveDO = new SystemOAuth2ApproveDO().setUserId(userId).setUserType(userType).setClientId(clientId).setScope(scope).setApproved(approved).setExpiresTime(expireTime);
        if (oauth2ApproveMapper.update(approveDO) == 1) {
            return;
        }
        // 失败，则说明不存在，进行更新
        oauth2ApproveMapper.insert(approveDO);
    }
}
