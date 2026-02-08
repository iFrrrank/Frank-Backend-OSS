package com.frank.cloud.module.system.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.system.entity.SystemMailAccountDO;
import com.frank.cloud.module.system.entity.SystemMailLogDO;
import com.frank.cloud.module.system.entity.SystemMailTemplateDO;
import com.frank.cloud.module.system.entity.vo.SystemMailLogPageReqVO;

import java.util.Map;

public interface SystemMailLogService {

    /**
     * 获取邮箱日志分页列表
     *
     * @param pageVO 分页请求
     * @return 邮箱日志分页列表
     */
    PageResult<SystemMailLogDO> getMailLogPage(SystemMailLogPageReqVO pageVO);

    /**
     * 获取邮箱日志
     *
     * @param id 邮箱日志 Id
     * @return 邮箱日志
     */
    SystemMailLogDO getMailLog(Long id);

    /**
     * 创建邮件日志
     *
     * @param userId          用户 Id
     * @param userType        用户类型
     * @param toMail          收件人邮件
     * @param account         邮件账号 Id
     * @param template        邮件模版
     * @param templateContent 邮件模版内容
     * @param templateParams  邮件模版参数
     * @param isSend          是否发送成功
     * @return 邮件日志 Id
     */
    Long createMailLog(Long userId, Integer userType, String toMail, SystemMailAccountDO account, SystemMailTemplateDO template,
                       String templateContent, Map<String, Object> templateParams, Boolean isSend);
}
