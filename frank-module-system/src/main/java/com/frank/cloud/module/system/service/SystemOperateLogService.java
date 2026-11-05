package com.frank.cloud.module.system.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.api.dto.OperateLogCreateReqDTO;
import com.frank.cloud.module.api.dto.OperateLogPageReqDTO;
import com.frank.cloud.module.system.entity.SystemOperateLogDO;
import com.frank.cloud.module.system.entity.vo.SystemOperateLogPageReqVO;

public interface SystemOperateLogService {

    /**
     * 获取操作日志
     *
     * @param id 操作日志 Id
     * @return 操作日志
     */
    SystemOperateLogDO getOperateLog(Long id);

    /**
     * 创建操作日志
     *
     * @param createReqDTO 创建操作日志请求
     */
    void createOperateLog(OperateLogCreateReqDTO createReqDTO);

    /**
     * 获取操作日志分页列表
     *
     * @param pageReqVO 分页请求
     * @return 操作日志分页列表
     */
    PageResult<SystemOperateLogDO> getOperateLogPage(SystemOperateLogPageReqVO pageReqVO);

    /**
     * 获取操作日志分页列表
     *
     * @param pageReqDTO 操作日志分页请求
     * @return 操作日志分页列表
     */
    PageResult<SystemOperateLogDO> getOperateLogPage(OperateLogPageReqDTO pageReqDTO);
}
