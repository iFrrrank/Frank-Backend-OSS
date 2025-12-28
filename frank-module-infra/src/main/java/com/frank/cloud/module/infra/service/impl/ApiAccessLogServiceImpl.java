package com.frank.cloud.module.infra.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.infra.entity.ApiAccessLogDO;
import com.frank.cloud.module.infra.entity.vo.ApiAccessLogPageReqVO;
import com.frank.cloud.module.infra.mapper.ApiAccessLogMapper;
import com.frank.cloud.module.infra.service.ApiAccessLogService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class ApiAccessLogServiceImpl implements ApiAccessLogService {

    @Resource
    private ApiAccessLogMapper apiAccessLogMapper;

    /**
     * 获取 API 访问日志分页列表
     *
     * @param pageReqVO API 访问日志分页请求
     * @return API 访问日志分页列表
     */
    @Override
    public PageResult<ApiAccessLogDO> getApiAccessLogPage(ApiAccessLogPageReqVO pageReqVO) {
        return apiAccessLogMapper.selectPage(pageReqVO);
    }
}
