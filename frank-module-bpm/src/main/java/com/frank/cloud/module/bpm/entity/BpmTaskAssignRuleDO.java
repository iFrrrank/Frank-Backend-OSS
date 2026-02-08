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
@TableName("bpm_task_assign_rule")
@EqualsAndHashCode(callSuper = true)
public class BpmTaskAssignRuleDO extends BaseDO {

    /**
     * Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 流程模型 Id
     */
    @TableField("model_id")
    private String modelId;

    /**
     * 流程定义 Id
     */
    @TableField("process_definition_id")
    private String processDefinitionId;

    /**
     * 流程任务定义的 key
     */
    @TableField("task_definition_key")
    private String taskDefinitionKey;

    /**
     * 规则类型
     */
    @TableField("type")
    private Byte type;

    /**
     * 规则值，JSON 数组
     */
    @TableField("options")
    private String options;
}
