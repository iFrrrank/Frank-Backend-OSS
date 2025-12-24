package com.frank.cloud.module.system.service;

import com.frank.cloud.module.system.entity.OAuth2ApproveDO;

import java.util.List;

public interface OAuth2ApproveService {

    /**
     * 获取用户已经授权的信息，排除已过期的
     *
     * @param userId   用户 Id
     * @param userType 用户类型
     * @param clientId OAuth2 客户端 Id
     * @return 授权是否通过
     */
    List<OAuth2ApproveDO> getApproveList(Long userId, Integer userType, String clientId);
}
