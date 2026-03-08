package com.frank.cloud.module.infra.api.impl;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.module.api.ApiAccessLogApi;
import com.frank.cloud.module.api.dto.ApiAccessLogCreateReqDTO;
import com.frank.cloud.module.infra.service.InfraApiAccessLogService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@RestController
@Validated
public class ApiAccessLogApiImpl implements ApiAccessLogApi {

    @Resource
    private InfraApiAccessLogService apiAccessLogService;

    @Override
    public CommonResult<Boolean> createApiAccessLog(ApiAccessLogCreateReqDTO createDTO) {
        apiAccessLogService.createApiAccessLog(createDTO);
        return success(true);
    }
}
