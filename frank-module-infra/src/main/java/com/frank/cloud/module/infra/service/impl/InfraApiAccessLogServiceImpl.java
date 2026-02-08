package com.frank.cloud.module.infra.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.infra.entity.InfraApiAccessLogDO;
import com.frank.cloud.module.infra.entity.vo.InfraApiAccessLogPageReqVO;
import com.frank.cloud.module.infra.mapper.InfraApiAccessLogMapper;
import com.frank.cloud.module.infra.service.InfraApiAccessLogService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class InfraApiAccessLogServiceImpl implements InfraApiAccessLogService {

    @Resource
    private InfraApiAccessLogMapper apiAccessLogMapper;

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
