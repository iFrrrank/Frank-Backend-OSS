package com.frank.cloud.module.system.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.api.dto.LoginLogCreateReqDTO;
import com.frank.cloud.module.system.entity.LoginLogDO;
import com.frank.cloud.module.system.entity.vo.LoginLogPageReqVO;

import javax.validation.Valid;

public interface LoginLogService {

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
    PageResult<LoginLogDO> getLoginLogPage(LoginLogPageReqVO pageReqVO);
}
