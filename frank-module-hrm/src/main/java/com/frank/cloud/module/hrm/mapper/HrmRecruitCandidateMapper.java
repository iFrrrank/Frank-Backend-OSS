package com.frank.cloud.module.hrm.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.module.hrm.entity.HrmRecruitCandidateDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface HrmRecruitCandidateMapper extends BaseMapperX<HrmRecruitCandidateDO> {

    default HrmRecruitCandidateDO selectByIdForUpdate(Long id) {
        return selectOneForUpdate(HrmRecruitCandidateDO::getId, id);
    }
}
