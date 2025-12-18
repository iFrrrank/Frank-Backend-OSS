package com.frank.cloud.framework.apilog.core.service.impl;

import com.frank.cloud.framework.apilog.core.service.ApiAccessLogFrameworkService;
import com.frank.cloud.module.api.ApiAccessLogApi;
import com.frank.cloud.module.api.dto.ApiAccessLogCreateReqDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;

/**
 * API 访问日志 Framework Service 实现类
 * 基于 {@link ApiAccessLogApi} 服务，记录访问日志
 */
@RequiredArgsConstructor
public class ApiAccessLogFrameworkServiceImpl implements ApiAccessLogFrameworkService {

    private final ApiAccessLogApi apiAccessLogApi;

    @Async
    @Override
    public void createApiAccessLog(ApiAccessLogCreateReqDTO reqDTO) {
        apiAccessLogApi.createApiAccessLog(reqDTO);
    }
}
