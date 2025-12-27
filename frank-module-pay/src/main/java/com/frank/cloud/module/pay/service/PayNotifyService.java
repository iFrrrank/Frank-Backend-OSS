package com.frank.cloud.module.pay.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.pay.entity.PayNotifyLogDO;
import com.frank.cloud.module.pay.entity.PayNotifyTaskDO;
import com.frank.cloud.module.pay.entity.vo.PayNotifyTaskPageReqVO;

import java.util.List;

public interface PayNotifyService {

    /**
     * 获取回调通知
     *
     * @param id 回调通知 Id
     * @return 回调通知
     */
    PayNotifyTaskDO getNotifyTask(Long id);

    /**
     * 获取回调日志列表
     *
     * @param taskId 任务 Id
     * @return 日志列表
     */
    List<PayNotifyLogDO> getNotifyLogList(Long taskId);

    /**
     * 获取回调通知分页列表
     *
     * @param pageReqVO 回调通知分页请求
     * @return 回调通知分页列表
     */
    PageResult<PayNotifyTaskDO> getNotifyTaskPage(PayNotifyTaskPageReqVO pageReqVO);

    /**
     * 创建回调通知任务
     *
     * @param type   类型
     * @param dataId 数据编号
     */
    void createPayNotifyTask(Integer type, Long dataId);
}
