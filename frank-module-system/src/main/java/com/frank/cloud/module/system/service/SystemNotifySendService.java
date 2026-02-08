package com.frank.cloud.module.system.service;

import java.util.Map;

public interface SystemNotifySendService {

    /**
     * 发送单条站内信给用户
     *
     * @param userId         用户 Id
     * @param userType       用户类型
     * @param templateCode   站内信模板 Id
     * @param templateParams 站内信模板参数
     * @return 发送日志 Id
     */
    Long sendSingleNotify(Long userId, Integer userType, String templateCode, Map<String, Object> templateParams);

    /**
     * 发送单条站内信给管理后台的用户
     * 当 mobile 为空时，使用 userId 加载对应管理员的手机号
     *
     * @param userId         用户 Id
     * @param templateCode   站内信模板 Id
     * @param templateParams 站内信模板参数
     * @return 发送日志 Id
     */
    Long sendSingleNotifyToAdmin(Long userId, String templateCode, Map<String, Object> templateParams);

    /**
     * 发送单条站内信给用户 APP 的用户
     * 当 mobile 为空时，使用 userId 加载对应会员的手机号
     *
     * @param userId         用户 Id
     * @param templateCode   站内信模板 Id
     * @param templateParams 站内信模板参数
     * @return 发送日志 Id
     */
    Long sendSingleNotifyToMember(Long userId, String templateCode, Map<String, Object> templateParams);
}
