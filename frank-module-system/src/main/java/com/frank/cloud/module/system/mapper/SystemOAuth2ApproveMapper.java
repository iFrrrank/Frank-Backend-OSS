package com.frank.cloud.module.system.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.system.entity.SystemOAuth2ApproveDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SystemOAuth2ApproveMapper extends BaseMapperX<SystemOAuth2ApproveDO> {

    default List<SystemOAuth2ApproveDO> selectListByUserIdAndUserTypeAndClientId(Long userId, Integer userType, String clientId) {
        return selectList(new LambdaQueryWrapperX<SystemOAuth2ApproveDO>()
                .eq(SystemOAuth2ApproveDO::getUserId, userId)
                .eq(SystemOAuth2ApproveDO::getUserType, userType)
                .eq(SystemOAuth2ApproveDO::getClientId, clientId));
    }

    default int update(SystemOAuth2ApproveDO updateObj) {
        return update(updateObj, new LambdaQueryWrapperX<SystemOAuth2ApproveDO>()
                .eq(SystemOAuth2ApproveDO::getUserId, updateObj.getUserId())
                .eq(SystemOAuth2ApproveDO::getUserType, updateObj.getUserType())
                .eq(SystemOAuth2ApproveDO::getClientId, updateObj.getClientId())
                .eq(SystemOAuth2ApproveDO::getScope, updateObj.getScope()));
    }
}
