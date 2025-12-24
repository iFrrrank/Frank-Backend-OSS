package com.frank.cloud.module.system.service.impl;

import com.frank.cloud.framework.common.util.date.DateUtils;
import com.frank.cloud.module.system.entity.OAuth2ApproveDO;
import com.frank.cloud.module.system.mapper.OAuth2ApproveMapper;
import com.frank.cloud.module.system.service.OAuth2ApproveService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.List;

@Service
@Validated
public class OAuth2ApproveServiceImpl implements OAuth2ApproveService {

    @Resource
    private OAuth2ApproveMapper oauth2ApproveMapper;

    /**
     * 获取用户已经授权的信息，排除已过期的
     *
     * @param userId   用户 Id
     * @param userType 用户类型
     * @param clientId OAuth2 客户端 Id
     * @return 授权是否通过
     */
    @Override
    public List<OAuth2ApproveDO> getApproveList(Long userId, Integer userType, String clientId) {
        List<OAuth2ApproveDO> approveDOs = oauth2ApproveMapper.selectListByUserIdAndUserTypeAndClientId(userId, userType, clientId);
        approveDOs.removeIf(o -> DateUtils.isExpired(o.getExpiresTime()));
        return approveDOs;
    }
}
