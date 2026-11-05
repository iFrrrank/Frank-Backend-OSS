package com.frank.cloud.module.system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@Accessors(chain = true)
@TableName(value = "system_notify_message", autoResultMap = true)
@EqualsAndHashCode(callSuper = true)
public class SystemNotifyMessageDO extends BaseDO {

    /**
     * 消息 Id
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
     * 模版 Id
     */
    @TableField("template_id")
    private Long templateId;

    /**
     * 模板编码
     */
    @TableField("template_code")
    private String templateCode;

    /**
     * 模版发送人名称
     */
    @TableField("template_nickname")
    private String templateNickname;

    /**
     * 模版内容
     */
    @TableField("template_content")
    private String templateContent;

    /**
     * 模版类型
     */
    @TableField("template_type")
    private Integer templateType;

    /**
     * 模版参数
     */
    @TableField(value = "template_params", typeHandler = JacksonTypeHandler.class)
    private Map<String, Object> templateParams;

    /**
     * 是否已读
     */
    @TableField("read_status")
    private Boolean readStatus;

    /**
     * 阅读时间
     */
    @TableField("read_time")
    private LocalDateTime readTime;
}
