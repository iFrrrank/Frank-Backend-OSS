package com.frank.cloud.module.bpm.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.bpm.entity.ProcessDefinitionInfoDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

@Mapper
public interface ProcessDefinitionInfoMapper extends BaseMapperX<ProcessDefinitionInfoDO> {

    default List<ProcessDefinitionInfoDO> selectListByProcessDefinitionIds(Collection<String> processDefinitionIds) {
        return selectList(ProcessDefinitionInfoDO::getProcessDefinitionId, processDefinitionIds);
    }

    default ProcessDefinitionInfoDO selectByProcessDefinitionId(String processDefinitionId) {
        return selectOne(ProcessDefinitionInfoDO::getProcessDefinitionId, processDefinitionId);
    }

    default void updateByModelId(String modelId, ProcessDefinitionInfoDO updateObj) {
        update(updateObj, new LambdaQueryWrapperX<ProcessDefinitionInfoDO>().eq(ProcessDefinitionInfoDO::getModelId, modelId));
    }
}
