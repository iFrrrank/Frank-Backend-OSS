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

import java.util.List;

@Data
@Accessors(chain = true)
@TableName(value = "system_sms_template", autoResultMap = true)
@EqualsAndHashCode(callSuper = true)
public class SystemSmsTemplateDO extends BaseDO {

    /**
     * 短信模板 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 短信类型
     */
    @TableField("type")
    private Integer type;

    /**
     * 开启状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 短信模板编码
     */
    @TableField("code")
    private String code;

    /**
     * 短信模板名称
     */
    @TableField("name")
    private String name;

    /**
     * 短信模板内容
     */
    @TableField("content")
    private String content;

    /**
     * 参数数组
     */
    @TableField(value = "params", typeHandler = JacksonTypeHandler.class)
    private List<String> params;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 短信 API 的模板 Id
     */
    @TableField("api_template_id")
    private String apiTemplateId;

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
}
