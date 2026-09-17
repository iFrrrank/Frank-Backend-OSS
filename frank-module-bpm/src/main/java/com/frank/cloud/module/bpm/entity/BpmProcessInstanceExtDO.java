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

import java.time.LocalDateTime;

@Data
@ToString
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
@TableName("bpm_process_instance_ext")
public class BpmProcessInstanceExtDO extends BaseDO {

    /**
     * Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 发起流程的用户 Id
     */
    @TableField("start_user_id")
    private Long startUserId;

    /**
     * 流程实例的名字
     */
    @TableField("name")
    private String name;

    /**
     * 流程实例 Id
     */
    @TableField("process_instance_id")
    private String processInstanceId;

    /**
     * 流程定义 Id
     */
    @TableField("process_definition_id")
    private String processDefinitionId;

    /**
     * 流程分类
     */
    @TableField("category")
    private String category;

    /**
     * 流程实例的状态
     */
    @TableField("status")
    private Byte status;

    /**
     * 流程实例的结果
     */
    @TableField("result")
    private Byte result;

    /**
     * 结束时间
     */
    @TableField("end_time")
    private LocalDateTime endTime;

    /**
     * 表单值
     */
    @TableField("form_variables")
    private String formVariables;
}
