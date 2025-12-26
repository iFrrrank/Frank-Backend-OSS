package com.frank.cloud.module.system.service;

import java.time.LocalDateTime;

public interface SmsLogService {

    /**
     * 更新日志的接收结果
     *
     * @param logId          日志 Id
     * @param success        是否接收成功
     * @param receiveTime    用户接收时间
     * @param apiReceiveCode API 接收结果的编码
     * @param apiReceiveMsg  API 接收结果的说明
     */
    void updateSmsReceiveResult(Long logId, Boolean success, LocalDateTime receiveTime, String apiReceiveCode, String apiReceiveMsg);
}
