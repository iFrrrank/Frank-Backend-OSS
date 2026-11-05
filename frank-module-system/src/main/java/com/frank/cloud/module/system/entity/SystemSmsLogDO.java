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
@TableName(value = "system_sms_log", autoResultMap = true)
@EqualsAndHashCode(callSuper = true)
public class SystemSmsLogDO extends BaseDO {

    /**
     * 短信日志 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 短信渠道 Id
     */
    @TableField("channel_id")
    private Long channelId;

    /**
     * 短信渠道编码
     */
    @TableField("channel_code")
    private String channelCode;

    /**
     * 短信模板 Id
     */
    @TableField("template_id")
    private Long templateId;

    /**
     * 短信模板编码
     */
    @TableField("template_code")
    private String templateCode;

    /**
     * 短信类型
     */
    @TableField("template_type")
    private Integer templateType;

    /**
     * 短信内容
     */
    @TableField("template_content")
    private String templateContent;

    /**
     * 短信参数
     */
    @TableField(value = "template_params", typeHandler = JacksonTypeHandler.class)
    private Map<String, Object> templateParams;

    /**
     * 短信 API 的模板 Id
     */
    @TableField("api_template_id")
    private String apiTemplateId;

    /**
     * 手机号
     */
    @TableField("mobile")
    private String mobile;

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
     * 发送结果的编码
     */
    @TableField("send_code")
    private Integer sendCode;

    /**
     * 发送结果的提示
     */
    @TableField("send_msg")
    private String sendMsg;

    /**
     * 短信 API 发送结果的编码
     */
    @TableField("api_send_code")
    private String apiSendCode;

    /**
     * 短信 API 发送失败的提示
     */
    @TableField("api_send_msg")
    private String apiSendMsg;

    /**
     * 短信 API 发送返回的唯一请求 Id
     */
    @TableField("api_request_id")
    private String apiRequestId;

    /**
     * 短信 API 发送返回的序号
     */
    @TableField("api_serial_no")
    private String apiSerialNo;

    /**
     * 接收状态
     */
    @TableField("receive_status")
    private Integer receiveStatus;

    /**
     * 接收时间
     */
    @TableField("receive_time")
    private LocalDateTime receiveTime;

    /**
     * API 接收结果的编码
     */
    @TableField("api_receive_code")
    private String apiReceiveCode;

    /**
     * API 接收结果的说明
     */
    @TableField("api_receive_msg")
    private String apiReceiveMsg;
}
