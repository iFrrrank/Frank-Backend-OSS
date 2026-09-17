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
@TableName("infra_api_access_log")
@EqualsAndHashCode(callSuper = true)
public class InfraApiAccessLogDO extends BaseDO {

    /**
     * {@link #requestParams} 的最大长度
     */
    public static final Integer REQUEST_PARAMS_MAX_LENGTH = 8000;

    /**
     * {@link #resultMsg} 的最大长度
     */
    public static final Integer RESULT_MSG_MAX_LENGTH = 512;

    /**
     * 访问日志 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 链路追踪 Id
     */
    @TableField("trace_id")
    private String traceId;

    /**
     * 用户 Id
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
     * 响应体
     */
    @TableField("response_body")
    private String responseBody;

    /**
     * 结果码
     */
    @TableField("result_code")
    private Integer resultCode;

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
     * 操作模块
     */
    @TableField("operate_module")
    private String operateModule;

    /**
     * 操作类型
     */
    @TableField("operate_name")
    private String operateName;

    /**
     * 操作类型
     */
    @TableField("operate_type")
    private Integer operateType;

    /**
     * 开始请求时间
     */
    @TableField("begin_time")
    private LocalDateTime beginTime;

    /**
     * 结束请求时间
     */
    @TableField("end_time")
    private LocalDateTime endTime;

    /**
     * 执行时长
     */
    @TableField("duration")
    private Integer duration;

    /**
     * 结果提示
     */
    @TableField("result_msg")
    private String resultMsg;
}
