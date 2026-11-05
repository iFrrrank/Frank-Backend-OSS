package com.frank.cloud.module.infra.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.api.dto.ApiErrorLogCreateReqDTO;
import com.frank.cloud.module.infra.entity.InfraApiErrorLogDO;
import com.frank.cloud.module.infra.entity.vo.InfraApiErrorLogPageReqVO;

import javax.validation.Valid;

public interface InfraApiErrorLogService {

    /**
     * 获取 API 错误日志
     *
     * @param id 错误日志 Id
     * @return API 错误日志
     */
    InfraApiErrorLogDO getApiErrorLog(Long id);

    /**
     * 创建 API 错误日志
     *
     * @param createReqDTO API 错误日志
     */
    void createApiErrorLog(ApiErrorLogCreateReqDTO createReqDTO);

    /**
     * 更新 API 错误日志的状态
     *
     * @param id            API 错误日志 Id
     * @param processStatus 处理状态
     * @param processUserId 处理人 Id
     */
    void updateApiErrorLogProcess(Long id, Integer processStatus, Long processUserId);

    /**
     * 获取 API 错误日志分页列表
     *
     * @param pageReqVO API 错误日志分页请求
     * @return API 错误日志分页列表
     */
    PageResult<InfraApiErrorLogDO> getApiErrorLogPage(@Valid InfraApiErrorLogPageReqVO pageReqVO);
}
