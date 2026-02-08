package com.frank.cloud.module.member.entity.convert;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.member.entity.MemberExperienceRecordDO;
import com.frank.cloud.module.member.entity.vo.MemberExperienceRecordRespVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**
 * 会员经验记录 Convert
 */
@Mapper
public interface MemberExperienceRecordConvert {

    MemberExperienceRecordConvert INSTANCE = Mappers.getMapper(MemberExperienceRecordConvert.class);

    MemberExperienceRecordRespVO convert(MemberExperienceRecordDO bean);

    MemberExperienceRecordDO convert(Long userId, Integer experience, Integer totalExperience, String bizId, Integer bizType, String title, String description);

    PageResult<MemberExperienceRecordRespVO> convertPage(PageResult<MemberExperienceRecordDO> page);
}
