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
@TableName(value = "system_notify_template", autoResultMap = true)
@EqualsAndHashCode(callSuper = true)
public class SystemNotifyTemplateDO extends BaseDO {

    /**
     * 模板 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 模板名称
     */
    @TableField("name")
    private String name;

    /**
     * 模版编码
     */
    @TableField("code")
    private String code;

    /**
     * 发送人名称
     */
    @TableField("nickname")
    private String nickname;

    /**
     * 模版内容
     */
    @TableField("content")
    private String content;

    /**
     * 类型
     */
    @TableField("type")
    private Integer type;

    /**
     * 参数数组
     */
    @TableField(value = "params", typeHandler = JacksonTypeHandler.class)
    private List<String> params;

    /**
     * 状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;
}
