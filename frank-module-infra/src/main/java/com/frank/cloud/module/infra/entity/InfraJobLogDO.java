package com.frank.cloud.module.infra.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

@Data
@Accessors(chain = true)
@TableName("infra_job_log")
@EqualsAndHashCode(callSuper = true)
public class InfraJobLogDO extends BaseDO {

    /**
     * 日志 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 任务 ID
     */
    @TableField("job_id")
    private Long jobId;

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
     * 第几次执行
     */
    @TableField("execute_index")
    private Byte executeIndex;

    /**
     * 开始执行时间
     */
    @TableField("begin_time")
    private LocalDateTime beginTime;

    /**
     * 结束执行时间
     */
    @TableField("end_time")
    private LocalDateTime endTime;

    /**
     * 执行时长
     */
    @TableField("duration")
    private Integer duration;

    /**
     * 任务状态
     */
    @TableField("status")
    private Byte status;

    /**
     * 结果数据
     */
    @TableField("result")
    private String result;
}
