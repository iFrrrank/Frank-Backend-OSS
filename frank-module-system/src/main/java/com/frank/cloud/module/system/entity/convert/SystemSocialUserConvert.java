package com.frank.cloud.module.system.entity.convert;

import com.frank.cloud.module.api.dto.SocialUserBindReqDTO;
import com.frank.cloud.module.system.entity.vo.SystemSocialUserBindReqVO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface SystemSocialUserConvert {

    SystemSocialUserConvert INSTANCE = Mappers.getMapper(SystemSocialUserConvert.class);

    @Mapping(source = "reqVO.type", target = "socialType")
    SocialUserBindReqDTO convert(Long userId, Integer userType, SystemSocialUserBindReqVO reqVO);
}
