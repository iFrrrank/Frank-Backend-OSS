package com.frank.cloud.module.system.service;

import com.frank.cloud.module.system.entity.SystemOAuth2ApproveDO;

import java.util.Collection;
import java.util.List;
import java.util.Map;

public interface SystemOAuth2ApproveService {

    /**
     * 获取用户已经授权的信息，排除已过期的
     *
     * @param userId   用户 Id
     * @param userType 用户类型
     * @param clientId OAuth2 客户端 Id
     * @return 授权是否通过
     */
    List<SystemOAuth2ApproveDO> getApproveList(Long userId, Integer userType, String clientId);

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
    boolean checkForPreApproval(Long userId, Integer userType, String clientId, Collection<String> requestedScopes);

    /**
     * 用户基于 scopes 的选项申请授权时，计算最终是否通过
     *
     * @param userId          用户 Id
     * @param userType        用户类型
     * @param clientId        OAuth2 客户端 Id
     * @param requestedScopes 授权范围
     * @return 授权是否通过
     */
    boolean updateAfterApproval(Long userId, Integer userType, String clientId, Map<String, Boolean> requestedScopes);
}
