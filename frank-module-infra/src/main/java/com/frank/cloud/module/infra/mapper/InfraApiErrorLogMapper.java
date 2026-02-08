package com.frank.cloud.module.infra.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.infra.entity.InfraApiErrorLogDO;
import com.frank.cloud.module.infra.entity.vo.InfraApiErrorLogPageReqVO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface InfraApiErrorLogMapper extends BaseMapperX<InfraApiErrorLogDO> {

    default PageResult<InfraApiErrorLogDO> selectPage(InfraApiErrorLogPageReqVO pageReqVO) {
        return selectPage(pageReqVO, new LambdaQueryWrapperX<InfraApiErrorLogDO>()
                .eqIfPresent(InfraApiErrorLogDO::getUserId, pageReqVO.getUserId())
                .eqIfPresent(InfraApiErrorLogDO::getUserType, pageReqVO.getUserType())
                .eqIfPresent(InfraApiErrorLogDO::getApplicationName, pageReqVO.getApplicationName())
                .likeIfPresent(InfraApiErrorLogDO::getRequestUrl, pageReqVO.getRequestUrl())
                .betweenIfPresent(InfraApiErrorLogDO::getExceptionTime, pageReqVO.getExceptionTime())
                .eqIfPresent(InfraApiErrorLogDO::getProcessStatus, pageReqVO.getProcessStatus())
                .orderByDesc(InfraApiErrorLogDO::getId)
        );
    }
}
