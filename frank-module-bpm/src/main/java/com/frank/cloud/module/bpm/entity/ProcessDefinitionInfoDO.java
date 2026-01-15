package com.frank.cloud.module.bpm.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

@Data
@ToString
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
@TableName("bpm_process_definition_info")
public class ProcessDefinitionInfoDO extends BaseDO {

    /**
     * Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 流程定义 Id
     */
    @TableField("process_definition_id")
    private String processDefinitionId;

    /**
     * 流程模型 Id
     */
    @TableField("model_id")
    private String modelId;

    /**
     * 图标
     */
    @TableField("icon")
    private String icon;

    /**
     * 描述
     */
    @TableField("description")
    private String description;

    /**
     * 表单类型
     */
    @TableField("form_type")
    private Byte formType;

    /**
     * 表单 Id
     */
    @TableField("form_id")
    private Long formId;

    /**
     * 表单的配置
     */
    @TableField("form_conf")
    private String formConf;

    /**
     * 表单项的数组
     */
    @TableField("form_fields")
    private String formFields;

    /**
     * 自定义表单的提交路径
     */
    @TableField("form_custom_create_path")
    private String formCustomCreatePath;

    /**
     * 自定义表单的查看路径
     */
    @TableField("form_custom_view_path")
    private String formCustomViewPath;
}
