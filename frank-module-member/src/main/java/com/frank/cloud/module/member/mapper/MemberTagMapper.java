package com.frank.cloud.module.member.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.member.entity.MemberTagDO;
import com.frank.cloud.module.member.entity.vo.MemberTagPageReqVO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface MemberTagMapper extends BaseMapperX<MemberTagDO> {

    default MemberTagDO selectByName(String name) {
        return selectOne(MemberTagDO::getName, name);
    }

    default PageResult<MemberTagDO> selectPage(MemberTagPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<MemberTagDO>()
                .likeIfPresent(MemberTagDO::getName, reqVO.getName())
                .betweenIfPresent(MemberTagDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(MemberTagDO::getId));
    }
}
