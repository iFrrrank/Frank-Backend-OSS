package com.frank.cloud.module.system.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.dto.LoginLogCreateReqDTO;
import com.frank.cloud.module.system.entity.SystemLoginLogDO;
import com.frank.cloud.module.system.entity.vo.SystemLoginLogPageReqVO;
import com.frank.cloud.module.system.mapper.SystemLoginLogMapper;
import com.frank.cloud.module.system.service.SystemLoginLogService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class SystemLoginLogServiceImpl implements SystemLoginLogService {

    @Resource
    private SystemLoginLogMapper loginLogMapper;

    /**
     * 获取登录日志
     *
     * @param id 登录日志 Id
     * @return 登录日志
     */
    @Override
    public SystemLoginLogDO getLoginLog(Long id) {
        return loginLogMapper.selectById(id);
    }

    /**
     * 创建登录日志
     *
     * @param reqDTO 日志信息
     */
    @Override
    public void createLoginLog(LoginLogCreateReqDTO reqDTO) {
        SystemLoginLogDO loginLog = BeanUtils.toBean(reqDTO, SystemLoginLogDO.class);
        loginLogMapper.insert(loginLog);
    }

    /**
     * 获取登录日志分页列表
     *
     * @param pageReqVO 分页请求
     * @return 登录日志分页列表
     */
    @Override
    public PageResult<SystemLoginLogDO> getLoginLogPage(SystemLoginLogPageReqVO pageReqVO) {
        return loginLogMapper.selectPage(pageReqVO);
    }
}
