package com.frank.cloud.module.bpm.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.bpm.entity.BpmProcessExpressionDO;
import com.frank.cloud.module.bpm.entity.vo.BpmProcessExpressionPageReqVO;
import com.frank.cloud.module.bpm.entity.vo.BpmProcessExpressionSaveReqVO;
import com.frank.cloud.module.bpm.mapper.BpmProcessExpressionMapper;
import com.frank.cloud.module.bpm.service.BpmProcessExpressionService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PROCESS_EXPRESSION_NOT_EXISTS;

@Service
public class BpmProcessExpressionServiceImpl implements BpmProcessExpressionService {

    @Resource
    private BpmProcessExpressionMapper processExpressionMapper;

    /**
     * 创建流程表达式
     *
     * @param createReqVO 创建流程表达式请求
     * @return 流程表达式 Id
     */
    @Override
    public Long createProcessExpression(BpmProcessExpressionSaveReqVO createReqVO) {
        // 插入
        BpmProcessExpressionDO processExpression = BeanUtils.toBean(createReqVO, BpmProcessExpressionDO.class);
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
    public void updateProcessExpression(BpmProcessExpressionSaveReqVO updateReqVO) {
        // 校验流程表达式是否存在
        validateProcessExpressionExists(updateReqVO.getId());
        // 更新
        BpmProcessExpressionDO updateObj = BeanUtils.toBean(updateReqVO, BpmProcessExpressionDO.class);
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
    public BpmProcessExpressionDO getProcessExpression(Long id) {
        return processExpressionMapper.selectById(id);
    }

    /**
     * 获取流程表达式分页列表
     *
     * @param pageReqVO 流程表达式分页请求
     * @return 流程表达式分页列表
     */
    @Override
    public PageResult<BpmProcessExpressionDO> getProcessExpressionPage(BpmProcessExpressionPageReqVO pageReqVO) {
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
