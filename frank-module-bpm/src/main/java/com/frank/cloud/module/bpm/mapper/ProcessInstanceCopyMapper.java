package com.frank.cloud.module.bpm.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.module.bpm.entity.ProcessInstanceCopyDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ProcessInstanceCopyMapper extends BaseMapperX<ProcessInstanceCopyDO> {

    default void deleteByProcessInstanceId(String processInstanceId) {
        delete(ProcessInstanceCopyDO::getProcessInstanceId, processInstanceId);
    }
}
