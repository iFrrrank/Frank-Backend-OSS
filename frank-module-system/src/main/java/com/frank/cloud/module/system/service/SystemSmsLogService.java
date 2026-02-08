package com.frank.cloud.module.system.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.system.entity.SystemSmsLogDO;
import com.frank.cloud.module.system.entity.SystemSmsTemplateDO;
import com.frank.cloud.module.system.entity.vo.SystemSmsLogPageReqVO;

import java.time.LocalDateTime;
import java.util.Map;

public interface SystemSmsLogService {

    /**
     * 创建短信日志
     *
     * @param mobile          手机号
     * @param userId          用户 Id
     * @param userType        用户类型
     * @param isSend          是否发送
     * @param template        短信模板
     * @param templateContent 短信内容
     * @param templateParams  短信参数
     * @return 发送日志 Id
     */
    Long createSmsLog(String mobile, Long userId, Integer userType, Boolean isSend, SystemSmsTemplateDO template, String templateContent, Map<String, Object> templateParams);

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

    /**
     * 获取短信日志分页列表
     *
     * @param pageReqVO 短信日志分页请求
     * @return 短信日志分页列表
     */
    PageResult<SystemSmsLogDO> getSmsLogPage(SystemSmsLogPageReqVO pageReqVO);
}
