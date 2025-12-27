package com.frank.cloud.module.pay.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

@Data
@Builder
@Accessors(chain = true)
@TableName("pay_notify_log")
@EqualsAndHashCode(callSuper = true)
public class PayNotifyLogDO extends BaseDO {

    /**
     * 支付通知日志 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 通知任务 Id
     */
    @TableField("task_id")
    private Long taskId;

    /**
     * 第几次被通知
     */
    @TableField("notify_times")
    private Integer notifyTimes;

    /**
     * HTTP 响应结果
     */
    @TableField("response")
    private String response;

    /**
     * 支付通知状态
     */
    @TableField("status")
    private Integer status;
}
