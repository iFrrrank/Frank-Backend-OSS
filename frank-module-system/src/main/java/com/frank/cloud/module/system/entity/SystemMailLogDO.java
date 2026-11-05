package com.frank.cloud.module.system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@TableName(value = "system_mail_log", autoResultMap = true)
@EqualsAndHashCode(callSuper = true)
public class SystemMailLogDO extends BaseDO {

    /**
     * 邮件日志 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户 Id
     */
    @TableField("user_id")
    private Long userId;

    /**
     * 用户类型
     */
    @TableField("user_type")
    private Integer userType;

    /**
     * 接收邮箱地址
     */
    @TableField("to_mail")
    private String toMail;

    /**
     * 邮箱账号 Id
     */
    @TableField("account_id")
    private Long accountId;

    /**
     * 发送邮箱地址
     */
    @TableField("from_mail")
    private String fromMail;

    /**
     * 邮件模板编号
     */
    @TableField("template_id")
    private Long templateId;

    /**
     * 邮件模板编码
     */
    @TableField("template_code")
    private String templateCode;

    /**
     * 模版发送人名称
     */
    @TableField("template_nickname")
    private String templateNickname;

    /**
     * 邮件标题
     */
    @TableField("template_title")
    private String templateTitle;

    /**
     * 邮件内容
     */
    @TableField("template_content")
    private String templateContent;

    /**
     * 邮件参数
     */
    @TableField(value = "template_params", typeHandler = JacksonTypeHandler.class)
    private Map<String, Object> templateParams;

    /**
     * 发送状态
     */
    @TableField("send_status")
    private Integer sendStatus;

    /**
     * 发送时间
     */
    @TableField("send_time")
    private LocalDateTime sendTime;

    /**
     * 发送返回的消息 Id
     */
    @TableField("send_message_id")
    private String sendMessageId;

    /**
     * 发送异常
     */
    @TableField("send_exception")
    private String sendException;
}
