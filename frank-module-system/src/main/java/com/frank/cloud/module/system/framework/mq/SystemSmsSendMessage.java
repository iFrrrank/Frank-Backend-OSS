package com.frank.cloud.module.system.framework.mq;

import com.frank.cloud.framework.common.core.KeyValue;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * 短信发送消息
 */
@Data
@Accessors(chain = true)
public class SystemSmsSendMessage {

    /**
     * 短信日志 Id
     */
    @NotNull(message = "短信日志 Id 不能为空")
    private Long logId;

    /**
     * 手机号
     */
    @NotNull(message = "手机号不能为空")
    private String mobile;

    /**
     * 短信渠道 Id
     */
    @NotNull(message = "短信渠道 Id 不能为空")
    private Long channelId;

    /**
     * 短信 API 的模板 Id
     */
    @NotNull(message = "短信 API 的模板 Id 不能为空")
    private String apiTemplateId;

    /**
     * 短信模板参数
     */
    private List<KeyValue<String, Object>> templateParams;
}
