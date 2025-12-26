package com.frank.cloud.module.system.service;

public interface SmsSendService {

    /**
     * 短信接收结果
     *
     * @param channelCode 短信渠道编码
     * @param text        短信结果内容
     * @throws Throwable 处理失败时，抛出异常
     */
    void receiveSmsStatus(String channelCode, String text) throws Throwable;
}
