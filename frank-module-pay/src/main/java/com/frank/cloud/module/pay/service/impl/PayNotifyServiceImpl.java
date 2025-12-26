package com.frank.cloud.module.pay.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.pay.entity.PayNotifyLogDO;
import com.frank.cloud.module.pay.entity.PayNotifyTaskDO;
import com.frank.cloud.module.pay.entity.vo.PayNotifyTaskPageReqVO;
import com.frank.cloud.module.pay.mapper.PayNotifyLogMapper;
import com.frank.cloud.module.pay.mapper.PayNotifyTaskMapper;
import com.frank.cloud.module.pay.service.PayNotifyService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class PayNotifyServiceImpl implements PayNotifyService {

    @Resource
    private PayNotifyTaskMapper notifyTaskMapper;

    @Resource
    private PayNotifyLogMapper notifyLogMapper;

    /**
     * 获取回调通知
     *
     * @param id 回调通知 Id
     * @return 回调通知
     */
    @Override
    public PayNotifyTaskDO getNotifyTask(Long id) {
        return notifyTaskMapper.selectById(id);
    }

    /**
     * 获取回调日志列表
     *
     * @param taskId 任务 Id
     * @return 日志列表
     */
    @Override
    public List<PayNotifyLogDO> getNotifyLogList(Long taskId) {
        return notifyLogMapper.selectListByTaskId(taskId);
    }

    /**
     * 获取回调通知分页列表
     *
     * @param pageReqVO 回调通知分页请求
     * @return 回调通知分页列表
     */
    @Override
    public PageResult<PayNotifyTaskDO> getNotifyTaskPage(PayNotifyTaskPageReqVO pageReqVO) {
        return notifyTaskMapper.selectPage(pageReqVO);
    }
}
