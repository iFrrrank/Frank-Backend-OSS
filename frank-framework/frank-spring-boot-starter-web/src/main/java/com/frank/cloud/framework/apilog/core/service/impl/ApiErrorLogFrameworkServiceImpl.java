package com.frank.cloud.framework.apilog.core.service.impl;

import com.frank.cloud.framework.apilog.core.service.ApiErrorLogFrameworkService;
import com.frank.cloud.module.api.ApiErrorLogApi;
import com.frank.cloud.module.api.dto.ApiErrorLogCreateReqDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;

/**
 * API 错误日志 Framework Service 实现类
 * 基于 {@link ApiErrorLogApi} 服务，记录错误日志
 */
@RequiredArgsConstructor
public class ApiErrorLogFrameworkServiceImpl implements ApiErrorLogFrameworkService {

    private final ApiErrorLogApi apiErrorLogApi;

    @Async
    @Override
    public void createApiErrorLog(ApiErrorLogCreateReqDTO reqDTO) {
        apiErrorLogApi.createApiErrorLog(reqDTO);
    }
}
