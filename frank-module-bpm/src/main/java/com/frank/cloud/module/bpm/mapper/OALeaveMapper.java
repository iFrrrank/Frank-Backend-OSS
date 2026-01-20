package com.frank.cloud.module.bpm.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.bpm.entity.OALeaveDO;
import com.frank.cloud.module.bpm.entity.vo.OALeavePageReqVO;
import org.apache.ibatis.annotations.Mapper;

@SuppressWarnings("checkstyle:AbbreviationAsWordInName")
@Mapper
public interface OALeaveMapper extends BaseMapperX<OALeaveDO> {

    default PageResult<OALeaveDO> selectPage(Long userId, OALeavePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<OALeaveDO>()
                .eqIfPresent(OALeaveDO::getUserId, userId)
                .eqIfPresent(OALeaveDO::getStatus, reqVO.getStatus())
                .eqIfPresent(OALeaveDO::getType, reqVO.getType())
                .likeIfPresent(OALeaveDO::getReason, reqVO.getReason())
                .betweenIfPresent(OALeaveDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(OALeaveDO::getId));
    }
}
