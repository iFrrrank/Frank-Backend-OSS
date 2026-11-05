package com.frank.cloud.module.infra.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.framework.common.util.string.StrUtils;
import com.frank.cloud.module.api.dto.ApiErrorLogCreateReqDTO;
import com.frank.cloud.module.enums.ApiErrorLogProcessStatusEnum;
import com.frank.cloud.module.infra.entity.InfraApiErrorLogDO;
import com.frank.cloud.module.infra.entity.vo.InfraApiErrorLogPageReqVO;
import com.frank.cloud.module.infra.mapper.InfraApiErrorLogMapper;
import com.frank.cloud.module.infra.service.InfraApiErrorLogService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.API_ERROR_LOG_NOT_FOUND;
import static com.frank.cloud.module.constants.ErrorCodeConstants.API_ERROR_LOG_PROCESSED;
import static com.frank.cloud.module.infra.entity.InfraApiErrorLogDO.REQUEST_PARAMS_MAX_LENGTH;

@Slf4j
@Service
public class InfraApiErrorLogServiceImpl implements InfraApiErrorLogService {

    @Resource
    private InfraApiErrorLogMapper apiErrorLogMapper;

    /**
     * 获取 API 错误日志
     *
     * @param id 错误日志 Id
     * @return API 错误日志
     */
    @Override
    public InfraApiErrorLogDO getApiErrorLog(Long id) {
        return apiErrorLogMapper.selectById(id);
    }

    /**
     * 创建 API 错误日志
     *
     * @param createReqDTO API 错误日志
     */
    @Override
    public void createApiErrorLog(ApiErrorLogCreateReqDTO createReqDTO) {
        InfraApiErrorLogDO apiErrorLog = BeanUtils.toBean(createReqDTO, InfraApiErrorLogDO.class).setProcessStatus(ApiErrorLogProcessStatusEnum.INIT.getStatus());
        apiErrorLog.setRequestParams(StrUtils.maxLength(apiErrorLog.getRequestParams(), REQUEST_PARAMS_MAX_LENGTH));
        try {
            apiErrorLogMapper.insert(apiErrorLog);
        } catch (Exception ex) {
            log.error("[createApiErrorLog][记录时({}) 发生异常]", createReqDTO, ex);
        }
    }

    /**
     * 更新 API 错误日志的状态
     *
     * @param id            API 错误日志 Id
     * @param processStatus 处理状态
     * @param processUserId 处理人 Id
     */
    @Override
    public void updateApiErrorLogProcess(Long id, Integer processStatus, Long processUserId) {
        InfraApiErrorLogDO errorLog = apiErrorLogMapper.selectById(id);
        if (errorLog == null) {
            throw exception(API_ERROR_LOG_NOT_FOUND);
        }
        if (!ApiErrorLogProcessStatusEnum.INIT.getStatus().equals(errorLog.getProcessStatus())) {
            throw exception(API_ERROR_LOG_PROCESSED);
        }
        // 标记处理
        apiErrorLogMapper.updateById(InfraApiErrorLogDO.builder().id(id).processStatus(processStatus).processUserId(processUserId).processTime(LocalDateTime.now()).build());
    }

    /**
     * 获取 API 错误日志分页列表
     *
     * @param pageReqVO API 错误日志分页请求
     * @return API 错误日志分页列表
     */
    @Override
    public PageResult<InfraApiErrorLogDO> getApiErrorLogPage(InfraApiErrorLogPageReqVO pageReqVO) {
        return apiErrorLogMapper.selectPage(pageReqVO);
    }
}
