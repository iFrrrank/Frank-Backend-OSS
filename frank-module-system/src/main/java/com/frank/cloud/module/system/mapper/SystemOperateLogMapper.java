package com.frank.cloud.module.system.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.api.dto.OperateLogPageReqDTO;
import com.frank.cloud.module.system.entity.SystemOperateLogDO;
import com.frank.cloud.module.system.entity.vo.SystemOperateLogPageReqVO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SystemOperateLogMapper extends BaseMapperX<SystemOperateLogDO> {

    default PageResult<SystemOperateLogDO> selectPage(SystemOperateLogPageReqVO pageReqDTO) {
        return selectPage(pageReqDTO, new LambdaQueryWrapperX<SystemOperateLogDO>()
                .eqIfPresent(SystemOperateLogDO::getUserId, pageReqDTO.getUserId())
                .eqIfPresent(SystemOperateLogDO::getBizId, pageReqDTO.getBizId())
                .likeIfPresent(SystemOperateLogDO::getType, pageReqDTO.getType())
                .likeIfPresent(SystemOperateLogDO::getSubType, pageReqDTO.getSubType())
                .likeIfPresent(SystemOperateLogDO::getAction, pageReqDTO.getAction())
                .betweenIfPresent(SystemOperateLogDO::getCreateTime, pageReqDTO.getCreateTime())
                .orderByDesc(SystemOperateLogDO::getId));
    }

    default PageResult<SystemOperateLogDO> selectPage(OperateLogPageReqDTO pageReqDTO) {
        return selectPage(pageReqDTO, new LambdaQueryWrapperX<SystemOperateLogDO>()
                .eqIfPresent(SystemOperateLogDO::getType, pageReqDTO.getType())
                .eqIfPresent(SystemOperateLogDO::getBizId, pageReqDTO.getBizId())
                .eqIfPresent(SystemOperateLogDO::getUserId, pageReqDTO.getUserId())
                .orderByDesc(SystemOperateLogDO::getId));
    }
}
