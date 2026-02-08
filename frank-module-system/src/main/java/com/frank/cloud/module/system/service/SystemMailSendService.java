package com.frank.cloud.module.system.service;

import java.util.Map;

public interface SystemMailSendService {

    /**
     * 发送单条邮件给管理后台的用户
     *
     * @param mail           邮箱账号
     * @param userId         用户 Id
     * @param templateCode   邮件模版 Id
     * @param templateParams 邮件模版参数
     * @return 发送日志 Id
     */
    Long sendSingleMailToAdmin(String mail, Long userId, String templateCode, Map<String, Object> templateParams);

    /**
     * 发送单条邮件给用户
     *
     * @param mail           邮箱账号
     * @param userId         用户 Id
     * @param userType       用户类型
     * @param templateCode   邮件模版 Id
     * @param templateParams 邮件模版参数
     * @return 发送日志 Id
     */
    Long sendSingleMail(String mail, Long userId, Integer userType, String templateCode, Map<String, Object> templateParams);
}
