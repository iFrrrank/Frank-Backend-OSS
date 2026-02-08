package com.frank.cloud.module.system.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.system.entity.SystemOperateLogDO;
import com.frank.cloud.module.system.entity.vo.SystemOperateLogPageReqVO;
import com.frank.cloud.module.system.mapper.SystemOperateLogMapper;
import com.frank.cloud.module.system.service.SystemOperateLogService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

@Service
@Validated
@Slf4j
public class SystemOperateLogServiceImpl implements SystemOperateLogService {

    @Resource
    private SystemOperateLogMapper operateLogMapper;

    /**
     * 获取操作日志分页列表
     *
     * @param pageReqVO 分页请求
     * @return 操作日志分页列表
     */
    @Override
    public PageResult<SystemOperateLogDO> getOperateLogPage(SystemOperateLogPageReqVO pageReqVO) {
        return operateLogMapper.selectPage(pageReqVO);
    }
}
