package com.frank.cloud.module.member.entity.convert;

import com.frank.cloud.module.member.entity.MemberConfigDO;
import com.frank.cloud.module.member.entity.vo.MemberConfigRespVO;
import com.frank.cloud.module.member.entity.vo.MemberConfigSaveReqVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface MemberConfigConvert {

    MemberConfigConvert INSTANCE = Mappers.getMapper(MemberConfigConvert.class);

    MemberConfigDO convert(MemberConfigSaveReqVO bean);

    MemberConfigRespVO convert(MemberConfigDO bean);
}
