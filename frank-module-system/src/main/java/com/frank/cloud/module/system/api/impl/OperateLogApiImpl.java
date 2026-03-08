package com.frank.cloud.module.system.api.impl;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.OperateLogApi;
import com.frank.cloud.module.api.dto.OperateLogCreateReqDTO;
import com.frank.cloud.module.api.dto.OperateLogPageReqDTO;
import com.frank.cloud.module.api.dto.OperateLogRespDTO;
import com.frank.cloud.module.system.entity.SystemOperateLogDO;
import com.frank.cloud.module.system.service.SystemOperateLogService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@RestController
@Validated
public class OperateLogApiImpl implements OperateLogApi {

    @Resource
    private SystemOperateLogService operateLogService;

    @Override
    public CommonResult<Boolean> createOperateLog(OperateLogCreateReqDTO createReqDTO) {
        operateLogService.createOperateLog(createReqDTO);
        return success(true);
    }

    @Override
    public CommonResult<PageResult<OperateLogRespDTO>> getOperateLogPage(OperateLogPageReqDTO pageReqDTO) {
        PageResult<SystemOperateLogDO> operateLogPage = operateLogService.getOperateLogPage(pageReqDTO);
        return success(BeanUtils.toBean(operateLogPage, OperateLogRespDTO.class));
    }
}
