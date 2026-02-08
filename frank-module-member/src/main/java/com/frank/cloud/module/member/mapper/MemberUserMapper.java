package com.frank.cloud.module.member.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.module.member.entity.MemberUserDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface MemberUserMapper extends BaseMapperX<MemberUserDO> {

    default Long selectCountByGroupId(Long groupId) {
        return selectCount(MemberUserDO::getGroupId, groupId);
    }

    default Long selectCountByLevelId(Long levelId) {
        return selectCount(MemberUserDO::getLevelId, levelId);
    }
}
