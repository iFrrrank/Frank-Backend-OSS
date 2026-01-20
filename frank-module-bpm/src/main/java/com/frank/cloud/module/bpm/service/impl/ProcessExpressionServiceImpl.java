package com.frank.cloud.module.bpm.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.bpm.entity.ProcessExpressionDO;
import com.frank.cloud.module.bpm.entity.vo.ProcessExpressionPageReqVO;
import com.frank.cloud.module.bpm.entity.vo.ProcessExpressionSaveReqVO;
import com.frank.cloud.module.bpm.mapper.ProcessExpressionMapper;
import com.frank.cloud.module.bpm.service.ProcessExpressionService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PROCESS_EXPRESSION_NOT_EXISTS;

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

    /**
     * 更新流程表达式
     *
     * @param updateReqVO 更新流程表达式请求
     */
    @Override
    public void updateProcessExpression(ProcessExpressionSaveReqVO updateReqVO) {
        // 校验流程表达式是否存在
        validateProcessExpressionExists(updateReqVO.getId());
        // 更新
        ProcessExpressionDO updateObj = BeanUtils.toBean(updateReqVO, ProcessExpressionDO.class);
        processExpressionMapper.updateById(updateObj);
    }

    /**
     * 删除流程表达式
     *
     * @param id 流程表达式 Id
     */
    @Override
    public void deleteProcessExpression(Long id) {
        // 校验流程表达式是否存在
        validateProcessExpressionExists(id);
        // 删除
        processExpressionMapper.deleteById(id);
    }

    /**
     * 获取流程表达式
     *
     * @param id 流程表达式 Id
     * @return 流程表达式
     */
    @Override
    public ProcessExpressionDO getProcessExpression(Long id) {
        return processExpressionMapper.selectById(id);
    }

    /**
     * 获取流程表达式分页列表
     *
     * @param pageReqVO 流程表达式分页请求
     * @return 流程表达式分页列表
     */
    @Override
    public PageResult<ProcessExpressionDO> getProcessExpressionPage(ProcessExpressionPageReqVO pageReqVO) {
        return processExpressionMapper.selectPage(pageReqVO);
    }

    /**
     * 校验流程表达式是否存在
     *
     * @param id 流程表达式 Id
     */
    private void validateProcessExpressionExists(Long id) {
        if (processExpressionMapper.selectById(id) == null) {
            throw exception(PROCESS_EXPRESSION_NOT_EXISTS);
        }
    }
}
