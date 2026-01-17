package com.frank.cloud.module.bpm.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.PageUtils;
import com.frank.cloud.module.bpm.entity.ProcessDefinitionInfoDO;
import com.frank.cloud.module.bpm.entity.vo.ProcessDefinitionPageReqVO;
import com.frank.cloud.module.bpm.mapper.ProcessDefinitionInfoMapper;
import com.frank.cloud.module.bpm.service.ProcessDefinitionService;
import org.flowable.engine.RepositoryService;
import org.flowable.engine.repository.Deployment;
import org.flowable.engine.repository.ProcessDefinition;
import org.flowable.engine.repository.ProcessDefinitionQuery;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.addIfNotNull;
import static java.util.Collections.emptyList;

@Service
public class ProcessDefinitionServiceImpl implements ProcessDefinitionService {

    @Resource
    private RepositoryService repositoryService;

    @Resource
    private ProcessDefinitionInfoMapper processDefinitionMapper;

    /**
     * 获取流程定义分页列表
     *
     * @param pageReqVO 流程定义分页请求
     * @return 流程定义分页列表
     */
    @Override
    public PageResult<ProcessDefinition> getProcessDefinitionPage(ProcessDefinitionPageReqVO pageReqVO) {
        ProcessDefinitionQuery query = repositoryService.createProcessDefinitionQuery();
        if (StrUtil.isNotBlank(pageReqVO.getKey())) {
            query.processDefinitionKey(pageReqVO.getKey());
        }
        // 执行查询
        long count = query.count();
        if (count == 0) {
            return PageResult.empty(count);
        }
        List<ProcessDefinition> list = query.orderByProcessDefinitionVersion().desc().listPage(PageUtils.getStart(pageReqVO), pageReqVO.getPageSize());
        return new PageResult<>(list, count);
    }

    /**
     * 获取 ids 对应的 Deployment 列表
     *
     * @param ids 部署 Ids
     * @return 流程部署列表
     */
    @Override
    public List<Deployment> getDeploymentList(Set<String> ids) {
        if (CollUtil.isEmpty(ids)) {
            return emptyList();
        }
        List<Deployment> list = new ArrayList<>(ids.size());
        for (String id : ids) {
            addIfNotNull(list, getDeployment(id));
        }
        return list;
    }

    /**
     * 获取流程部署
     *
     * @param id 部署 Id
     * @return 流程部署
     */
    @Override
    public Deployment getDeployment(String id) {
        if (StrUtil.isEmpty(id)) {
            return null;
        }
        return repositoryService.createDeploymentQuery().deploymentId(id).singleResult();
    }

    /**
     * 获取流程定义列表
     *
     * @param ids 流程定义 Ids
     * @return 流程定义列表
     */
    @Override
    public List<ProcessDefinitionInfoDO> getProcessDefinitionInfoList(Collection<String> ids) {
        return processDefinitionMapper.selectListByProcessDefinitionIds(ids);
    }
}
