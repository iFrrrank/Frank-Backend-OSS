package com.frank.cloud.module.system.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.system.entity.SystemOAuth2RefreshTokenDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SystemOAuth2RefreshTokenMapper extends BaseMapperX<SystemOAuth2RefreshTokenDO> {

    default int deleteByRefreshToken(String refreshToken) {
        return delete(new LambdaQueryWrapperX<SystemOAuth2RefreshTokenDO>().eq(SystemOAuth2RefreshTokenDO::getRefreshToken, refreshToken));
    }

    default SystemOAuth2RefreshTokenDO selectByRefreshToken(String refreshToken) {
        return selectOne(SystemOAuth2RefreshTokenDO::getRefreshToken, refreshToken);
    }
}
