package com.frank.cloud.module.infra.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

@Getter
@Setter
@Accessors(chain = true)
@TableName("infra_job")
public class InfraJob implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 任务Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 任务名称
     */
    @TableField("name")
    private String name;

    /**
     * 任务状态
     */
    @TableField("status")
    private Byte status;

    /**
     * 处理器的名字
     */
    @TableField("handler_name")
    private String handlerName;

    /**
     * 处理器的参数
     */
    @TableField("handler_param")
    private String handlerParam;

    /**
     * CRON 表达式
     */
    @TableField("cron_expression")
    private String cronExpression;

    /**
     * 重试次数
     */
    @TableField("retry_count")
    private Integer retryCount;

    /**
     * 重试间隔
     */
    @TableField("retry_interval")
    private Integer retryInterval;

    /**
     * 监控超时时间
     */
    @TableField("monitor_timeout")
    private Integer monitorTimeout;

    /**
     * 创建者
     */
    @TableField("creator")
    private String creator;

    /**
     * 更新者
     */
    @TableField("updater")
    private String updater;

    /**
     * 创建时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 更新时间
     */
    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;

    /**
     * 逻辑删除，0：否；1：是
     */
    @TableField("is_deleted")
    private Boolean isDeleted;
}
