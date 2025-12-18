package com.frank.cloud.framework.apilog.core.service;


import com.frank.cloud.module.api.dto.ApiAccessLogCreateReqDTO;

/**
 * API 访问日志 Framework Service 接口
 */
public interface ApiAccessLogFrameworkService {

    /**
     * 创建 API 访问日志
     *
     * @param reqDTO API 访问日志
     */
    void createApiAccessLog(ApiAccessLogCreateReqDTO reqDTO);
}
