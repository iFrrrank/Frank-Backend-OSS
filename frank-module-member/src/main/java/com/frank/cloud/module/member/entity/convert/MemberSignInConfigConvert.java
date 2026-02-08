package com.frank.cloud.module.member.entity.convert;

import com.frank.cloud.module.member.entity.MemberSignInConfigDO;
import com.frank.cloud.module.member.entity.vo.MemberSignInConfigCreateReqVO;
import com.frank.cloud.module.member.entity.vo.MemberSignInConfigRespVO;
import com.frank.cloud.module.member.entity.vo.MemberSignInConfigUpdateReqVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 签到规则 Convert
 */
@Mapper
public interface MemberSignInConfigConvert {

    MemberSignInConfigConvert INSTANCE = Mappers.getMapper(MemberSignInConfigConvert.class);

    MemberSignInConfigDO convert(MemberSignInConfigCreateReqVO bean);

    MemberSignInConfigDO convert(MemberSignInConfigUpdateReqVO bean);

    MemberSignInConfigRespVO convert(MemberSignInConfigDO bean);

    List<MemberSignInConfigRespVO> convertList(List<MemberSignInConfigDO> list);
}
