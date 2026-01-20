package com.frank.cloud.module.bpm.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.bpm.entity.ProcessListenerDO;
import com.frank.cloud.module.bpm.entity.vo.ProcessListenerPageReqVO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ProcessListenerMapper extends BaseMapperX<ProcessListenerDO> {

    default PageResult<ProcessListenerDO> selectPage(ProcessListenerPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ProcessListenerDO>()
                .likeIfPresent(ProcessListenerDO::getName, reqVO.getName())
                .eqIfPresent(ProcessListenerDO::getType, reqVO.getType())
                .eqIfPresent(ProcessListenerDO::getEvent, reqVO.getEvent())
                .eqIfPresent(ProcessListenerDO::getStatus, reqVO.getStatus())
                .orderByDesc(ProcessListenerDO::getId));
    }
}
