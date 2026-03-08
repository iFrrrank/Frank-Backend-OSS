package com.frank.cloud.module.infra.api.impl;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.module.api.ApiErrorLogApi;
import com.frank.cloud.module.api.dto.ApiErrorLogCreateReqDTO;
import com.frank.cloud.module.infra.service.InfraApiErrorLogService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@RestController
@Validated
public class ApiErrorLogApiImpl implements ApiErrorLogApi {

    @Resource
    private InfraApiErrorLogService apiErrorLogService;

    @Override
    public CommonResult<Boolean> createApiErrorLog(ApiErrorLogCreateReqDTO createDTO) {
        apiErrorLogService.createApiErrorLog(createDTO);
        return success(true);
    }
}
