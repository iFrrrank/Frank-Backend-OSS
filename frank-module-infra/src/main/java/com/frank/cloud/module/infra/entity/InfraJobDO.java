package com.frank.cloud.module.infra.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
@TableName("infra_job")
@EqualsAndHashCode(callSuper = true)
public class InfraJobDO extends BaseDO {

    /**
     * 任务 Id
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
}
