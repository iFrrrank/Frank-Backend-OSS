package com.frank.cloud.module.system.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.system.entity.SystemMailLogDO;
import com.frank.cloud.module.system.entity.vo.SystemMailLogPageReqVO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SystemMailLogMapper extends BaseMapperX<SystemMailLogDO> {

    default PageResult<SystemMailLogDO> selectPage(SystemMailLogPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SystemMailLogDO>()
                .eqIfPresent(SystemMailLogDO::getUserId, reqVO.getUserId())
                .eqIfPresent(SystemMailLogDO::getUserType, reqVO.getUserType())
                .likeIfPresent(SystemMailLogDO::getToMail, reqVO.getToMail())
                .eqIfPresent(SystemMailLogDO::getAccountId, reqVO.getAccountId())
                .eqIfPresent(SystemMailLogDO::getTemplateId, reqVO.getTemplateId())
                .eqIfPresent(SystemMailLogDO::getSendStatus, reqVO.getSendStatus())
                .betweenIfPresent(SystemMailLogDO::getSendTime, reqVO.getSendTime())
                .orderByDesc(SystemMailLogDO::getId));
    }
}
