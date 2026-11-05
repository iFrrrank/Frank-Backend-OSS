package com.frank.cloud.module.infra.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.framework.common.util.string.StrUtils;
import com.frank.cloud.module.api.dto.ApiAccessLogCreateReqDTO;
import com.frank.cloud.module.infra.entity.InfraApiAccessLogDO;
import com.frank.cloud.module.infra.entity.vo.InfraApiAccessLogPageReqVO;
import com.frank.cloud.module.infra.mapper.InfraApiAccessLogMapper;
import com.frank.cloud.module.infra.service.InfraApiAccessLogService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import static com.frank.cloud.module.infra.entity.InfraApiAccessLogDO.RESULT_MSG_MAX_LENGTH;
import static com.frank.cloud.module.infra.entity.InfraApiErrorLogDO.REQUEST_PARAMS_MAX_LENGTH;

@Service
public class InfraApiAccessLogServiceImpl implements InfraApiAccessLogService {

    @Resource
    private InfraApiAccessLogMapper apiAccessLogMapper;

    /**
     * 获取 API 访问日志
     *
     * @param id 访问日志 Id
     * @return API 访问日志
     */
    @Override
    public InfraApiAccessLogDO getApiAccessLog(Long id) {
        return apiAccessLogMapper.selectById(id);
    }

    /**
     * 创建 API 访问日志
     *
     * @param createDTO API 访问日志
     */
    @Override
    public void createApiAccessLog(ApiAccessLogCreateReqDTO createDTO) {
        InfraApiAccessLogDO apiAccessLog = BeanUtils.toBean(createDTO, InfraApiAccessLogDO.class);
        apiAccessLog.setRequestParams(StrUtils.maxLength(apiAccessLog.getRequestParams(), REQUEST_PARAMS_MAX_LENGTH));
        apiAccessLog.setResultMsg(StrUtils.maxLength(apiAccessLog.getResultMsg(), RESULT_MSG_MAX_LENGTH));
        apiAccessLogMapper.insert(apiAccessLog);
    }

    /**
     * 获取 API 访问日志分页列表
     *
     * @param pageReqVO API 访问日志分页请求
     * @return API 访问日志分页列表
     */
    @Override
    public PageResult<InfraApiAccessLogDO> getApiAccessLogPage(InfraApiAccessLogPageReqVO pageReqVO) {
        return apiAccessLogMapper.selectPage(pageReqVO);
    }
}
