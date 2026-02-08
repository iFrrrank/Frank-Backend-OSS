package com.frank.cloud.module.bpm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.bpm.entity.BpmProcessListenerDO;
import com.frank.cloud.module.bpm.entity.vo.BpmProcessListenerPageReqVO;
import com.frank.cloud.module.bpm.entity.vo.BpmProcessListenerSaveReqVO;

import javax.validation.Valid;

public interface BpmProcessListenerService {

    /**
     * 创建流程监听器
     *
     * @param createReqVO 创建流程监听器请求
     * @return 流程监听器 Id
     */
    Long createProcessListener(@Valid BpmProcessListenerSaveReqVO createReqVO);

    /**
     * 更新流程监听器
     *
     * @param updateReqVO 更新流程监听器请求
     */
    void updateProcessListener(@Valid BpmProcessListenerSaveReqVO updateReqVO);

    /**
     * 删除流程监听器
     *
     * @param id 流程监听器 Id
     */
    void deleteProcessListener(Long id);

    /**
     * 获取流程监听器
     *
     * @param id 流程监听器 Id
     * @return 流程监听器
     */
    BpmProcessListenerDO getProcessListener(Long id);

    /**
     * 获取流程监听器分页列表
     *
     * @param pageReqVO 流程监听器分页请求
     * @return 流程监听器分页列表
     */
    PageResult<BpmProcessListenerDO> getProcessListenerPage(@Valid BpmProcessListenerPageReqVO pageReqVO);
}
