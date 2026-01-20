package com.frank.cloud.module.bpm.service.impl;

import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.bpm.entity.ProcessExpressionDO;
import com.frank.cloud.module.bpm.entity.vo.ProcessExpressionSaveReqVO;
import com.frank.cloud.module.bpm.mapper.ProcessExpressionMapper;
import com.frank.cloud.module.bpm.service.ProcessExpressionService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class ProcessExpressionServiceImpl implements ProcessExpressionService {

    @Resource
    private ProcessExpressionMapper processExpressionMapper;

    /**
     * 创建流程表达式
     *
     * @param createReqVO 创建流程表达式请求
     * @return 流程表达式 Id
     */
    @Override
    public Long createProcessExpression(ProcessExpressionSaveReqVO createReqVO) {
        // 插入
        ProcessExpressionDO processExpression = BeanUtils.toBean(createReqVO, ProcessExpressionDO.class);
        processExpressionMapper.insert(processExpression);
        // 返回
        return processExpression.getId();
    }
}
