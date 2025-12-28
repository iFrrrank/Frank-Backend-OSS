package com.frank.cloud.module.infra.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.infra.entity.ApiAccessLogDO;
import com.frank.cloud.module.infra.entity.vo.ApiAccessLogPageReqVO;

public interface ApiAccessLogService {

    /**
     * 获取 API 访问日志分页列表
     *
     * @param pageReqVO API 访问日志分页请求
     * @return API 访问日志分页列表
     */
    PageResult<ApiAccessLogDO> getApiAccessLogPage(ApiAccessLogPageReqVO pageReqVO);
}
