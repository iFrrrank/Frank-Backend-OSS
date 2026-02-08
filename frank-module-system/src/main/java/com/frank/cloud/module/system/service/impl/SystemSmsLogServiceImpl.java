package com.frank.cloud.module.system.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.enums.SmsReceiveStatusEnum;
import com.frank.cloud.module.enums.SmsSendStatusEnum;
import com.frank.cloud.module.system.entity.SystemSmsLogDO;
import com.frank.cloud.module.system.entity.SystemSmsTemplateDO;
import com.frank.cloud.module.system.entity.vo.SystemSmsLogPageReqVO;
import com.frank.cloud.module.system.mapper.SystemSmsLogMapper;
import com.frank.cloud.module.system.service.SystemSmsLogService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.Objects;

@Service
public class SystemSmsLogServiceImpl implements SystemSmsLogService {

    @Resource
    private SystemSmsLogMapper smsLogMapper;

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
    @Override
    public Long createSmsLog(String mobile, Long userId, Integer userType, Boolean isSend, SystemSmsTemplateDO template, String templateContent, Map<String, Object> templateParams) {
        SystemSmsLogDO.SystemSmsLogDOBuilder logBuilder = SystemSmsLogDO.builder();
        // 根据是否要发送，设置状态
        logBuilder.sendStatus(Objects.equals(isSend, true) ? SmsSendStatusEnum.INIT.getStatus() : SmsSendStatusEnum.IGNORE.getStatus());
        // 设置手机相关字段
        logBuilder.mobile(mobile).userId(userId).userType(userType);
        // 设置模板相关字段
        logBuilder.templateId(template.getId()).templateCode(template.getCode()).templateType(template.getType());
        logBuilder.templateContent(templateContent).templateParams(templateParams).apiTemplateId(template.getApiTemplateId());
        // 设置渠道相关字段
        logBuilder.channelId(template.getChannelId()).channelCode(template.getChannelCode());
        // 设置接收相关字段
        logBuilder.receiveStatus(SmsReceiveStatusEnum.INIT.getStatus());

        // 插入数据库
        SystemSmsLogDO smsLogDO = logBuilder.build();
        smsLogMapper.insert(smsLogDO);
        return smsLogDO.getId();
    }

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
        smsLogMapper.updateById(SystemSmsLogDO.builder().id(logId).receiveStatus(receiveStatus.getStatus())
                .receiveTime(receiveTime).apiReceiveCode(apiReceiveCode).apiReceiveMsg(apiReceiveMsg).build());
    }

    /**
     * 获取短信日志分页列表
     *
     * @param pageReqVO 短信日志分页请求
     * @return 短信日志分页列表
     */
    @Override
    public PageResult<SystemSmsLogDO> getSmsLogPage(SystemSmsLogPageReqVO pageReqVO) {
        return smsLogMapper.selectPage(pageReqVO);
    }
}
