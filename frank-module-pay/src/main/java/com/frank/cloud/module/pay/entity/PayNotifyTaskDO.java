package com.frank.cloud.module.pay.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.util.Date;

@Data
@Accessors(chain = true)
@TableName("pay_notify_task")
@EqualsAndHashCode(callSuper = true)
public class PayNotifyTaskDO extends BaseDO {

    /**
     * 支付通知任务 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 应用 Id
     */
    @TableField("app_id")
    private Long appId;

    /**
     * 通知类型
     */
    @TableField("type")
    private Integer type;

    /**
     * 数据 Id，根据不同 type 进行关联
     */
    @TableField("data_id")
    private Long dataId;

    /**
     * 商户订单 Id
     */
    @TableField("merchant_order_id")
    private String merchantOrderId;

    /**
     * 商户退款 Id
     */
    @TableField()
    private String merchantRefundId;

    /**
     * 商户转账 Id
     */
    private String merchantTransferId;

    /**
     * 通知状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 下一次通知时间
     */
    @TableField("next_notify_time")
    private Date nextNotifyTime;

    /**
     * 最后一次执行时间
     */
    @TableField("last_execute_time")
    private Date lastExecuteTime;

    /**
     * 当前通知次数
     */
    @TableField("notify_times")
    private Integer notifyTimes;

    /**
     * 最大可通知次数
     */
    @TableField("max_notify_times")
    private Integer maxNotifyTimes;

    /**
     * 通知地址
     */
    @TableField("notify_url")
    private String notifyUrl;
}
