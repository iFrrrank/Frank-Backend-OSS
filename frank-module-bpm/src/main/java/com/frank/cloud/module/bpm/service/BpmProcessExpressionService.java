package com.frank.cloud.module.bpm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.bpm.entity.BpmProcessExpressionDO;
import com.frank.cloud.module.bpm.entity.vo.BpmProcessExpressionPageReqVO;
import com.frank.cloud.module.bpm.entity.vo.BpmProcessExpressionSaveReqVO;

import javax.validation.Valid;

public interface BpmProcessExpressionService {

    /**
     * 创建流程表达式
     *
     * @param createReqVO 创建流程表达式请求
     * @return 流程表达式 Id
     */
    Long createProcessExpression(@Valid BpmProcessExpressionSaveReqVO createReqVO);

    /**
     * 更新流程表达式
     *
     * @param updateReqVO 更新流程表达式请求
     */
    void updateProcessExpression(@Valid BpmProcessExpressionSaveReqVO updateReqVO);

    /**
     * 删除流程表达式
     *
     * @param id 流程表达式 Id
     */
    void deleteProcessExpression(Long id);

    /**
     * 获取流程表达式
     *
     * @param id 流程表达式 Id
     * @return 流程表达式
     */
    BpmProcessExpressionDO getProcessExpression(Long id);

    /**
     * 获取流程表达式分页列表
     *
     * @param pageReqVO 流程表达式分页请求
     * @return 流程表达式分页列表
     */
    PageResult<BpmProcessExpressionDO> getProcessExpressionPage(@Valid BpmProcessExpressionPageReqVO pageReqVO);
}
