package com.frank.cloud.module.infra.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.api.dto.ApiAccessLogCreateReqDTO;
import com.frank.cloud.module.infra.entity.InfraApiAccessLogDO;
import com.frank.cloud.module.infra.entity.vo.InfraApiAccessLogPageReqVO;

public interface InfraApiAccessLogService {

    /**
     * 获取 API 访问日志
     *
     * @param id 访问日志 Id
     * @return API 访问日志
     */
    InfraApiAccessLogDO getApiAccessLog(Long id);

    /**
     * 创建 API 访问日志
     *
     * @param createDTO API 访问日志
     */
    void createApiAccessLog(ApiAccessLogCreateReqDTO createDTO);

    /**
     * 获取 API 访问日志分页列表
     *
     * @param pageReqVO API 访问日志分页请求
     * @return API 访问日志分页列表
     */
    PageResult<InfraApiAccessLogDO> getApiAccessLogPage(InfraApiAccessLogPageReqVO pageReqVO);
}
