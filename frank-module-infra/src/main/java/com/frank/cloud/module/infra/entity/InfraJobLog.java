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
@TableName("infra_job_log")
public class InfraJobLog implements Serializable {

    private static final long serialVersionUID = 1L;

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
    private Date beginTime;

    /**
     * 结束执行时间
     */
    @TableField("end_time")
    private Date endTime;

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
