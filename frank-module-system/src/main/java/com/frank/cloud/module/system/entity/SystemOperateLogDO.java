package com.frank.cloud.module.system.entity;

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
@TableName("system_operate_log")
@EqualsAndHashCode(callSuper = true)
public class SystemOperateLogDO extends BaseDO {

    /**
     * 操作日志 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 链路追踪 Id
     * 一般来说，通过链路追踪编号，可以将访问日志，错误日志，链路追踪日志，logger 打印日志等，结合在一起，从而进行排错。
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
    private Integer userType;

    /**
     * 操作模块类型
     */
    @TableField("type")
    private String type;

    /**
     * 操作名
     */
    @TableField("sub_type")
    private String subType;

    /**
     * 操作数据模块 Id
     */
    @TableField("biz_id")
    private Long bizId;

    /**
     * 操作内容
     */
    @TableField("action")
    private String action;

    /**
     * 拓展字段
     */
    @TableField("extra")
    private String extra;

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
     * Java 方法名
     */
    @TableField("java_method")
    private String javaMethod;

    /**
     * Java 方法的参数
     */
    @TableField("java_method_args")
    private String javaMethodArgs;

    /**
     * 执行时长
     */
    @TableField("duration")
    private Integer duration;

    /**
     * 结果码
     */
    @TableField("result_code")
    private Integer resultCode;

    /**
     * 结果提示
     */
    @TableField("result_msg")
    private String resultMsg;

    /**
     * 操作类型
     */
    @TableField("operate_type")
    private Integer operateType;
}
