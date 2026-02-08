package com.frank.cloud.module.system.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.system.entity.SystemSmsLogDO;
import com.frank.cloud.module.system.entity.vo.SystemSmsLogPageReqVO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SystemSmsLogMapper extends BaseMapperX<SystemSmsLogDO> {

    default PageResult<SystemSmsLogDO> selectPage(SystemSmsLogPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SystemSmsLogDO>()
                .eqIfPresent(SystemSmsLogDO::getChannelId, reqVO.getChannelId())
                .eqIfPresent(SystemSmsLogDO::getTemplateId, reqVO.getTemplateId())
                .likeIfPresent(SystemSmsLogDO::getMobile, reqVO.getMobile())
                .eqIfPresent(SystemSmsLogDO::getSendStatus, reqVO.getSendStatus())
                .betweenIfPresent(SystemSmsLogDO::getSendTime, reqVO.getSendTime())
                .eqIfPresent(SystemSmsLogDO::getReceiveStatus, reqVO.getReceiveStatus())
                .betweenIfPresent(SystemSmsLogDO::getReceiveTime, reqVO.getReceiveTime())
                .orderByDesc(SystemSmsLogDO::getId));
    }
}
