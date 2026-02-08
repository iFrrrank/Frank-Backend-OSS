package com.frank.cloud.module.system.service;

import java.util.Map;

public interface SystemSmsSendService {

    /**
     * 短信接收结果
     *
     * @param channelCode 短信渠道编码
     * @param text        短信结果内容
     * @throws Throwable 处理失败时，抛出异常
     */
    void receiveSmsStatus(String channelCode, String text) throws Throwable;

    /**
     * 发送单条短信给管理后台的用户
     * 当 mobile 为空时，使用 userId 加载对应管理员的手机号
     *
     * @param mobile         手机号
     * @param userId         用户 Id
     * @param templateCode   短信模板 Id
     * @param templateParams 短信模板参数
     * @return 发送日志 Id
     */
    Long sendSingleSmsToAdmin(String mobile, Long userId, String templateCode, Map<String, Object> templateParams);

    /**
     * 发送单条短信给用户
     *
     * @param mobile         手机号
     * @param userId         用户 Id
     * @param userType       用户类型
     * @param templateCode   短信模板 Id
     * @param templateParams 短信模板参数
     * @return 发送日志 Id
     */
    Long sendSingleSms(String mobile, Long userId, Integer userType, String templateCode, Map<String, Object> templateParams);
}
