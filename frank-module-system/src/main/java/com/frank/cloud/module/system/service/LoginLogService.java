package com.frank.cloud.module.system.service;

import com.frank.cloud.module.api.dto.LoginLogCreateReqDTO;

import javax.validation.Valid;

public interface LoginLogService {

    /**
     * 创建登录日志
     *
     * @param reqDTO 日志信息
     */
    void createLoginLog(@Valid LoginLogCreateReqDTO reqDTO);
}
