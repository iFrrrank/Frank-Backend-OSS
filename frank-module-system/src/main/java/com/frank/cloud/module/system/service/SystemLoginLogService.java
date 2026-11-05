package com.frank.cloud.module.system.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.api.dto.LoginLogCreateReqDTO;
import com.frank.cloud.module.system.entity.SystemLoginLogDO;
import com.frank.cloud.module.system.entity.vo.SystemLoginLogPageReqVO;

import javax.validation.Valid;

public interface SystemLoginLogService {

    /**
     * 获取登录日志
     *
     * @param id 登录日志 Id
     * @return 登录日志
     */
    SystemLoginLogDO getLoginLog(Long id);

    /**
     * 创建登录日志
     *
     * @param reqDTO 日志信息
     */
    void createLoginLog(@Valid LoginLogCreateReqDTO reqDTO);

    /**
     * 获取登录日志分页列表
     *
     * @param pageReqVO 分页请求
     * @return 登录日志分页列表
     */
    PageResult<SystemLoginLogDO> getLoginLogPage(SystemLoginLogPageReqVO pageReqVO);
}
