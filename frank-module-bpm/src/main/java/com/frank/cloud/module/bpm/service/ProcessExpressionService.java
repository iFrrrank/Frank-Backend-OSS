package com.frank.cloud.module.bpm.service;

import com.frank.cloud.module.bpm.entity.vo.ProcessExpressionSaveReqVO;

import javax.validation.Valid;

public interface ProcessExpressionService {

    /**
     * 创建流程表达式
     *
     * @param createReqVO 创建流程表达式请求
     * @return 流程表达式 Id
     */
    Long createProcessExpression(@Valid ProcessExpressionSaveReqVO createReqVO);
}
