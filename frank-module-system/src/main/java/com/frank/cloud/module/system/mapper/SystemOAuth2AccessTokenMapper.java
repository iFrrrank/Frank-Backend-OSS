package com.frank.cloud.module.system.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.system.entity.SystemOAuth2AccessTokenDO;
import com.frank.cloud.module.system.entity.vo.SystemOAuth2AccessTokenPageReqVO;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface SystemOAuth2AccessTokenMapper extends BaseMapperX<SystemOAuth2AccessTokenDO> {

    default SystemOAuth2AccessTokenDO selectByAccessToken(String accessToken) {
        return selectOne(SystemOAuth2AccessTokenDO::getAccessToken, accessToken);
    }

    default List<SystemOAuth2AccessTokenDO> selectListByRefreshToken(String refreshToken) {
        return selectList(SystemOAuth2AccessTokenDO::getRefreshToken, refreshToken);
    }

    default PageResult<SystemOAuth2AccessTokenDO> selectPage(SystemOAuth2AccessTokenPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SystemOAuth2AccessTokenDO>()
                .eqIfPresent(SystemOAuth2AccessTokenDO::getUserId, reqVO.getUserId())
                .eqIfPresent(SystemOAuth2AccessTokenDO::getUserType, reqVO.getUserType())
                .likeIfPresent(SystemOAuth2AccessTokenDO::getClientId, reqVO.getClientId())
                .gt(SystemOAuth2AccessTokenDO::getExpiresTime, LocalDateTime.now())
                .orderByDesc(SystemOAuth2AccessTokenDO::getId));
    }

    default List<SystemOAuth2AccessTokenDO> selectListByUserIdAndUserType(Long userId, Integer userType) {
        return selectList(SystemOAuth2AccessTokenDO::getUserId, userId,
                SystemOAuth2AccessTokenDO::getUserType, userType);
    }
}
