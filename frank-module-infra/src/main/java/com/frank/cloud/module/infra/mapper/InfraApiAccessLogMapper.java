package com.frank.cloud.module.infra.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.infra.entity.InfraApiAccessLogDO;
import com.frank.cloud.module.infra.entity.vo.InfraApiAccessLogPageReqVO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface InfraApiAccessLogMapper extends BaseMapperX<InfraApiAccessLogDO> {

    default PageResult<InfraApiAccessLogDO> selectPage(InfraApiAccessLogPageReqVO pageReqVO) {
        return selectPage(pageReqVO, new LambdaQueryWrapperX<InfraApiAccessLogDO>()
                .eqIfPresent(InfraApiAccessLogDO::getUserId, pageReqVO.getUserId())
                .eqIfPresent(InfraApiAccessLogDO::getUserType, pageReqVO.getUserType())
                .eqIfPresent(InfraApiAccessLogDO::getApplicationName, pageReqVO.getApplicationName())
                .likeIfPresent(InfraApiAccessLogDO::getRequestUrl, pageReqVO.getRequestUrl())
                .betweenIfPresent(InfraApiAccessLogDO::getBeginTime, pageReqVO.getBeginTime())
                .geIfPresent(InfraApiAccessLogDO::getDuration, pageReqVO.getDuration())
                .eqIfPresent(InfraApiAccessLogDO::getResultCode, pageReqVO.getResultCode())
                .orderByDesc(InfraApiAccessLogDO::getId)
        );
    }
}
