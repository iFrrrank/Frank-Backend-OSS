package com.frank.cloud.module.member.entity.convert;

import com.frank.cloud.module.member.entity.MemberAddressDO;
import com.frank.cloud.module.member.entity.vo.MemberAddressRespVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 用户收件地址 Convert
 */
@Mapper
public interface MemberAddressConvert {

    MemberAddressConvert INSTANCE = Mappers.getMapper(MemberAddressConvert.class);

    List<MemberAddressRespVO> convertList2(List<MemberAddressDO> list);
}
