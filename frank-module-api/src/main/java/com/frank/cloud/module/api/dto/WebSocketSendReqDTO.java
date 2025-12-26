package com.frank.cloud.module.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotEmpty;

@Data
@Accessors(chain = true)
@Schema(description = "RPC 服务 - WebSocket 消息发送 Request DTO")
public class WebSocketSendReqDTO {

    @Schema(description = "Session 编号", example = "1024")
    private String sessionId;

    @Schema(description = "用户 Id", example = "1024")
    private Long userId;

    @Schema(description = "用户类型", example = "1")
    private Integer userType;

    @Schema(description = "消息类型", example = "message")
    @NotEmpty(message = "消息类型不能为空")
    private String messageType;

    @Schema(description = "消息内容", example = "{\"name\":\"frank\"}}")
    @NotEmpty(message = "消息内容不能为空")
    private String messageContent;
}
