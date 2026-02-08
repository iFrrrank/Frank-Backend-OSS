package com.frank.cloud.module.system.framework.sms.core.client.dto;

import lombok.Data;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

/**
 * 消息接收 Response DTO
 */
@Data
@Accessors(chain = true)
public class SystemSmsReceiveRespDTO {

    /**
     * 是否接收成功
     */
    private Boolean success;

    /**
     * API 接收结果的编码
     */
    private String errorCode;

    /**
     * API 接收结果的说明
     */
    private String errorMsg;

    /**
     * 手机号
     */
    private String mobile;

    /**
     * 用户接收时间
     */
    private LocalDateTime receiveTime;

    /**
     * 短信 API 发送返回的序号
     */
    private String serialNo;

    /**
     * 短信日志 Id
     * 对应 SystemSysSmsLogDO 的编号
     */
    private Long logId;
}
