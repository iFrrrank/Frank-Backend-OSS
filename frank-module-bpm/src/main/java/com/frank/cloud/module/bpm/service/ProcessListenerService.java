package com.frank.cloud.module.bpm.service;

import com.frank.cloud.module.bpm.entity.ProcessListenerDO;
import com.frank.cloud.module.bpm.entity.vo.ProcessListenerSaveReqVO;

import javax.validation.Valid;

public interface ProcessListenerService {

    /**
     * 创建流程监听器
     *
     * @param createReqVO 创建流程监听器请求
     * @return 流程监听器 Id
     */
    Long createProcessListener(@Valid ProcessListenerSaveReqVO createReqVO);

    /**
     * 更新流程监听器
     *
     * @param updateReqVO 更新流程监听器请求
     */
    void updateProcessListener(@Valid ProcessListenerSaveReqVO updateReqVO);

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
    ProcessListenerDO getProcessListener(Long id);
}
