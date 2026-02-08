package com.frank.cloud.module.bpm.service.impl;

import cn.hutool.core.util.StrUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.bpm.entity.BpmProcessListenerDO;
import com.frank.cloud.module.bpm.entity.vo.BpmProcessListenerPageReqVO;
import com.frank.cloud.module.bpm.entity.vo.BpmProcessListenerSaveReqVO;
import com.frank.cloud.module.bpm.mapper.BpmProcessListenerMapper;
import com.frank.cloud.module.bpm.service.BpmProcessListenerService;
import com.frank.cloud.module.enums.BpmProcessListenerTypeEnum;
import com.frank.cloud.module.enums.BpmProcessListenerValueTypeEnum;
import org.flowable.engine.delegate.JavaDelegate;
import org.flowable.engine.delegate.TaskListener;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PROCESS_LISTENER_CLASS_IMPLEMENTS_ERROR;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PROCESS_LISTENER_CLASS_NOT_FOUND;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PROCESS_LISTENER_EXPRESSION_INVALID;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PROCESS_LISTENER_NOT_EXISTS;

@Service
public class BpmProcessListenerServiceImpl implements BpmProcessListenerService {

    @Resource
    private BpmProcessListenerMapper processListenerMapper;

    /**
     * 创建流程监听器
     *
     * @param createReqVO 创建流程监听器请求
     * @return 流程监听器 Id
     */
    @Override
    public Long createProcessListener(BpmProcessListenerSaveReqVO createReqVO) {
        // 校验
        validateCreateProcessListenerValue(createReqVO);
        // 插入
        BpmProcessListenerDO processListener = BeanUtils.toBean(createReqVO, BpmProcessListenerDO.class);
        processListenerMapper.insert(processListener);
        return processListener.getId();
    }

    /**
     * 更新流程监听器
     *
     * @param updateReqVO 更新流程监听器请求
     */
    @Override
    public void updateProcessListener(BpmProcessListenerSaveReqVO updateReqVO) {
        // 校验流程监视器是否存在
        validateProcessListenerExists(updateReqVO.getId());
        validateCreateProcessListenerValue(updateReqVO);
        // 更新
        BpmProcessListenerDO updateObj = BeanUtils.toBean(updateReqVO, BpmProcessListenerDO.class);
        processListenerMapper.updateById(updateObj);
    }

    /**
     * 删除流程监听器
     *
     * @param id 流程监听器 Id
     */
    @Override
    public void deleteProcessListener(Long id) {
        // 校验流程监视器是否存在
        validateProcessListenerExists(id);
        // 删除
        processListenerMapper.deleteById(id);
    }

    /**
     * 获取流程监听器
     *
     * @param id 流程监听器 Id
     * @return 流程监听器
     */
    @Override
    public BpmProcessListenerDO getProcessListener(Long id) {
        return processListenerMapper.selectById(id);
    }

    /**
     * 获取流程监听器分页列表
     *
     * @param pageReqVO 流程监听器分页请求
     * @return 流程监听器分页列表
     */
    @Override
    public PageResult<BpmProcessListenerDO> getProcessListenerPage(BpmProcessListenerPageReqVO pageReqVO) {
        return processListenerMapper.selectPage(pageReqVO);
    }

    /**
     * 校验创建流程监视器值
     *
     * @param createReqVO 创建流程监听器请求
     */
    private void validateCreateProcessListenerValue(BpmProcessListenerSaveReqVO createReqVO) {
        // class 类型
        if (createReqVO.getValueType().equals(BpmProcessListenerValueTypeEnum.CLASS.getType())) {
            try {
                Class<?> clazz = Class.forName(createReqVO.getValue());
                if (createReqVO.getType().equals(BpmProcessListenerTypeEnum.EXECUTION.getType()) && !JavaDelegate.class.isAssignableFrom(clazz)) {
                    throw exception(PROCESS_LISTENER_CLASS_IMPLEMENTS_ERROR, createReqVO.getValue(), JavaDelegate.class.getName());
                } else if (createReqVO.getType().equals(BpmProcessListenerTypeEnum.TASK.getType()) && !TaskListener.class.isAssignableFrom(clazz)) {
                    throw exception(PROCESS_LISTENER_CLASS_IMPLEMENTS_ERROR, createReqVO.getValue(), TaskListener.class.getName());
                }
            } catch (ClassNotFoundException e) {
                throw exception(PROCESS_LISTENER_CLASS_NOT_FOUND, createReqVO.getValue());
            }
            return;
        }
        // 表达式
        if (!StrUtil.startWith(createReqVO.getValue(), "${") || !StrUtil.endWith(createReqVO.getValue(), "}")) {
            throw exception(PROCESS_LISTENER_EXPRESSION_INVALID, createReqVO.getValue());
        }
    }

    /**
     * 校验流程监视器是否存在
     *
     * @param id 流程监视器 Id
     */
    private void validateProcessListenerExists(Long id) {
        if (processListenerMapper.selectById(id) == null) {
            throw exception(PROCESS_LISTENER_NOT_EXISTS);
        }
    }
}
