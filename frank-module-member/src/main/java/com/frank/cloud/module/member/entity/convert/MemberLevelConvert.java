package com.frank.cloud.module.member.entity.convert;

import com.frank.cloud.module.api.dto.MemberLevelRespDTO;
import com.frank.cloud.module.member.entity.MemberLevelDO;
import com.frank.cloud.module.member.entity.vo.MemberLevelCreateReqVO;
import com.frank.cloud.module.member.entity.vo.MemberLevelRespVO;
import com.frank.cloud.module.member.entity.vo.MemberLevelSimpleRespVO;
import com.frank.cloud.module.member.entity.vo.MemberLevelUpdateReqVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 会员等级 Convert
 */
@Mapper
public interface MemberLevelConvert {

    MemberLevelConvert INSTANCE = Mappers.getMapper(MemberLevelConvert.class);

    MemberLevelDO convert(MemberLevelCreateReqVO bean);

    MemberLevelDO convert(MemberLevelUpdateReqVO bean);

    MemberLevelRespVO convert(MemberLevelDO bean);

    MemberLevelRespDTO convert2(MemberLevelDO bean);

    List<MemberLevelRespVO> convertList(List<MemberLevelDO> list);

    List<MemberLevelSimpleRespVO> convertSimpleList(List<MemberLevelDO> list);
}
