package com.frank.cloud.module.system.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.system.entity.OperateLogDO;
import com.frank.cloud.module.system.entity.vo.OperateLogPageReqVO;

public interface OperateLogService {

    /**
     * 获取操作日志分页列表
     *
     * @param pageReqVO 分页请求
     * @return 操作日志分页列表
     */
    PageResult<OperateLogDO> getOperateLogPage(OperateLogPageReqVO pageReqVO);
}
