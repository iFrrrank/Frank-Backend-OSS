package com.frank.cloud.module.bpm.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.bpm.entity.ProcessInstanceCopyDO;
import com.frank.cloud.module.bpm.entity.vo.ProcessInstanceCopyPageReqVO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ProcessInstanceCopyMapper extends BaseMapperX<ProcessInstanceCopyDO> {

    default void deleteByProcessInstanceId(String processInstanceId) {
        delete(ProcessInstanceCopyDO::getProcessInstanceId, processInstanceId);
    }

    default PageResult<ProcessInstanceCopyDO> selectPage(Long loginUserId, ProcessInstanceCopyPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ProcessInstanceCopyDO>()
                .eqIfPresent(ProcessInstanceCopyDO::getUserId, loginUserId)
                .likeIfPresent(ProcessInstanceCopyDO::getProcessInstanceName, reqVO.getProcessInstanceName())
                .betweenIfPresent(ProcessInstanceCopyDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ProcessInstanceCopyDO::getId));
    }
}
