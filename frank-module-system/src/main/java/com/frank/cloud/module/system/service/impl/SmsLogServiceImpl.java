package com.frank.cloud.module.system.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.enums.SmsReceiveStatusEnum;
import com.frank.cloud.module.system.entity.SmsLogDO;
import com.frank.cloud.module.system.entity.vo.SmsLogPageReqVO;
import com.frank.cloud.module.system.mapper.SmsLogMapper;
import com.frank.cloud.module.system.service.SmsLogService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.Objects;

@Service
public class SmsLogServiceImpl implements SmsLogService {

    @Resource
    private SmsLogMapper smsLogMapper;

    /**
     * 更新日志的接收结果
     *
     * @param logId          日志 Id
     * @param success        是否接收成功
     * @param receiveTime    用户接收时间
     * @param apiReceiveCode API 接收结果的编码
     * @param apiReceiveMsg  API 接收结果的说明
     */
    @Override
    public void updateSmsReceiveResult(Long logId, Boolean success, LocalDateTime receiveTime, String apiReceiveCode, String apiReceiveMsg) {
        SmsReceiveStatusEnum receiveStatus = Objects.equals(success, true) ? SmsReceiveStatusEnum.SUCCESS : SmsReceiveStatusEnum.FAILURE;
        smsLogMapper.updateById(SmsLogDO.builder().id(logId).receiveStatus(receiveStatus.getStatus())
                .receiveTime(receiveTime).apiReceiveCode(apiReceiveCode).apiReceiveMsg(apiReceiveMsg).build());
    }

    /**
     * 获取短信日志分页列表
     *
     * @param pageReqVO 短信日志分页请求
     * @return 短信日志分页列表
     */
    @Override
    public PageResult<SmsLogDO> getSmsLogPage(SmsLogPageReqVO pageReqVO) {
        return smsLogMapper.selectPage(pageReqVO);
    }
}
