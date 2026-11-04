package com.frank.cloud.module.infra.api.impl;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.module.api.ConfigApi;
import com.frank.cloud.module.infra.entity.InfraConfigDO;
import com.frank.cloud.module.infra.service.InfraConfigService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@RestController
@Validated
public class ConfigApiImpl implements ConfigApi {

    @Resource
    private InfraConfigService configService;

    @Override
    public CommonResult<String> getConfigValueByKey(String key) {
        InfraConfigDO config = configService.getConfigByKey(key);
        return success(config != null ? config.getValue() : null);
    }
}
