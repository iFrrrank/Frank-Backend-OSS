package com.frank.cloud.module.infra.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.enums.ApiErrorLogProcessStatusEnum;
import com.frank.cloud.module.infra.entity.ApiErrorLogDO;
import com.frank.cloud.module.infra.entity.vo.ApiErrorLogPageReqVO;
import com.frank.cloud.module.infra.mapper.ApiErrorLogMapper;
import com.frank.cloud.module.infra.service.ApiErrorLogService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.API_ERROR_LOG_NOT_FOUND;
import static com.frank.cloud.module.constants.ErrorCodeConstants.API_ERROR_LOG_PROCESSED;

@Service
public class ApiErrorLogServiceImpl implements ApiErrorLogService {

    @Resource
    private ApiErrorLogMapper apiErrorLogMapper;

    @Override
    public void updateApiErrorLogProcess(Long id, Integer processStatus, Long processUserId) {
        ApiErrorLogDO errorLog = apiErrorLogMapper.selectById(id);
        if (errorLog == null) {
            throw exception(API_ERROR_LOG_NOT_FOUND);
        }
        if (!ApiErrorLogProcessStatusEnum.INIT.getStatus().equals(errorLog.getProcessStatus())) {
            throw exception(API_ERROR_LOG_PROCESSED);
        }
        // 标记处理
        apiErrorLogMapper.updateById(ApiErrorLogDO.builder().id(id).processStatus(processStatus).processUserId(processUserId).processTime(LocalDateTime.now()).build());
    }

    /**
     * 获取 API 错误日志分页列表
     *
     * @param pageReqVO API 错误日志分页请求
     * @return API 错误日志分页列表
     */
    @Override
    public PageResult<ApiErrorLogDO> getApiErrorLogPage(ApiErrorLogPageReqVO pageReqVO) {
        return apiErrorLogMapper.selectPage(pageReqVO);
    }
}
