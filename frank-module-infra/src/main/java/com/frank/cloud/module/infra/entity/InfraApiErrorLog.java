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
@TableName("infra_api_error_log")
public class InfraApiErrorLog implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 错误日志Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 链路追踪Id
     */
    @TableField("trace_id")
    private String traceId;

    /**
     * 用户Id
     */
    @TableField("user_id")
    private Long userId;

    /**
     * 用户类型
     */
    @TableField("user_type")
    private Byte userType;

    /**
     * 应用名
     */
    @TableField("application_name")
    private String applicationName;

    /**
     * 请求方法名
     */
    @TableField("request_method")
    private String requestMethod;

    /**
     * 请求地址
     */
    @TableField("request_url")
    private String requestUrl;

    /**
     * 请求参数
     */
    @TableField("request_params")
    private String requestParams;

    /**
     * 用户 IP
     */
    @TableField("user_ip")
    private String userIp;

    /**
     * 浏览器 UA
     */
    @TableField("user_agent")
    private String userAgent;

    /**
     * 异常发生时间
     */
    @TableField("exception_time")
    private Date exceptionTime;

    /**
     * 异常名
     */
    @TableField("exception_name")
    private String exceptionName;

    /**
     * 异常导致的消息
     */
    @TableField("exception_message")
    private String exceptionMessage;

    /**
     * 异常导致的根消息
     */
    @TableField("exception_root_cause_message")
    private String exceptionRootCauseMessage;

    /**
     * 异常的栈轨迹
     */
    @TableField("exception_stack_trace")
    private String exceptionStackTrace;

    /**
     * 异常发生的类全名
     */
    @TableField("exception_class_name")
    private String exceptionClassName;

    /**
     * 异常发生的类文件
     */
    @TableField("exception_file_name")
    private String exceptionFileName;

    /**
     * 异常发生的方法名
     */
    @TableField("exception_method_name")
    private String exceptionMethodName;

    /**
     * 异常发生的方法所在行
     */
    @TableField("exception_line_number")
    private Integer exceptionLineNumber;

    /**
     * 处理状态
     */
    @TableField("process_status")
    private Byte processStatus;

    /**
     * 处理时间
     */
    @TableField("process_time")
    private Date processTime;

    /**
     * 处理用户编号
     */
    @TableField("process_user_id")
    private Integer processUserId;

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
