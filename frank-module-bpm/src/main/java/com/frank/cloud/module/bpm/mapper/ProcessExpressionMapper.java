package com.frank.cloud.module.bpm.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.bpm.entity.ProcessExpressionDO;
import com.frank.cloud.module.bpm.entity.vo.ProcessExpressionPageReqVO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ProcessExpressionMapper extends BaseMapperX<ProcessExpressionDO> {

    default PageResult<ProcessExpressionDO> selectPage(ProcessExpressionPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ProcessExpressionDO>()
                .likeIfPresent(ProcessExpressionDO::getName, reqVO.getName())
                .eqIfPresent(ProcessExpressionDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(ProcessExpressionDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ProcessExpressionDO::getId));
    }
}
