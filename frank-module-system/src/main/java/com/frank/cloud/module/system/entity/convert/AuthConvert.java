package com.frank.cloud.module.system.entity.convert;

import com.frank.cloud.module.system.entity.OAuth2AccessTokenDO;
import com.frank.cloud.module.system.entity.vo.AuthLoginRespVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AuthConvert {

    AuthConvert INSTANCE = Mappers.getMapper(AuthConvert.class);

    AuthLoginRespVO convert(OAuth2AccessTokenDO bean);
}
