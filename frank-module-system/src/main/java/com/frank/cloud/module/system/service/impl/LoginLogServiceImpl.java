package com.frank.cloud.module.system.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.dto.LoginLogCreateReqDTO;
import com.frank.cloud.module.system.entity.LoginLogDO;
import com.frank.cloud.module.system.entity.vo.LoginLogPageReqVO;
import com.frank.cloud.module.system.mapper.LoginLogMapper;
import com.frank.cloud.module.system.service.LoginLogService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class LoginLogServiceImpl implements LoginLogService {

    @Resource
    private LoginLogMapper loginLogMapper;

    /**
     * 创建登录日志
     *
     * @param reqDTO 日志信息
     */
    @Override
    public void createLoginLog(LoginLogCreateReqDTO reqDTO) {
        LoginLogDO loginLog = BeanUtils.toBean(reqDTO, LoginLogDO.class);
        loginLogMapper.insert(loginLog);
    }

    /**
     * 获取登录日志分页列表
     *
     * @param pageReqVO 分页请求
     * @return 登录日志分页列表
     */
    @Override
    public PageResult<LoginLogDO> getLoginLogPage(LoginLogPageReqVO pageReqVO) {
        return loginLogMapper.selectPage(pageReqVO);
    }
}
