package com.frank.cloud.module.infra.api.impl;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.module.api.FileApi;
import com.frank.cloud.module.api.dto.FileCreateReqDTO;
import com.frank.cloud.module.infra.service.InfraFileService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@RestController
@Validated
public class FileApiImpl implements FileApi {

    @Resource
    private InfraFileService fileService;

    @Override
    public CommonResult<String> createFile(FileCreateReqDTO createReqDTO) {
        return success(fileService.createFile(createReqDTO.getContent(), createReqDTO.getName(), createReqDTO.getDirectory(), createReqDTO.getType()));
    }
}
